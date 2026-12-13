// GyroMonitor.java
package frc.robot.subsystems;

import org.wpilib.math.geometry.Pose2d;
import org.wpilib.math.geometry.Rotation2d;
import org.wpilib.smartdashboard.Field2d;
import org.wpilib.telemetry.Telemetry;

/** Gyro'nun çalıştığını görmek için: yönü terminale yazar ve sahada dönen bir robot olarak gösterir. */
public class GyroMonitor {
    private static final int kPrintEveryLoops = 25; // 25 x 0.02 sn = yarım saniyede bir yazdır
    private static final double kMinChangeDeg = 0.5; // bundan az değişimde yazdırma

    // Gyro sahada sadece yön gösterir, konum sabit tutulur
    private final Field2d gyroField = new Field2d();
    private int loopCount = 0;
    private double lastPrintedDeg = Double.NaN;

    /** robotPeriodic içinde her döngüde çağrılır. */
    public void periodic(GyroIO gyro) {
        Rotation2d rotation = gyro.getRotation();
        double degrees = rotation.getDegrees();

        // Sahada sabit bir noktada, gyro yönüne dönen robot
        gyroField.setRobotPose(new Pose2d(8.0, 4.0, rotation));
        Telemetry.log("GyroField", gyroField);

        // Terminale sadece yön değiştiğinde ve yarım saniyede bir yazdır
        loopCount++;
        if (loopCount >= kPrintEveryLoops) {
            loopCount = 0;
            if (Double.isNaN(lastPrintedDeg) || Math.abs(degrees - lastPrintedDeg) >= kMinChangeDeg) {
                System.out.printf("Gyro yönü: %.1f derece%n", degrees);
                lastPrintedDeg = degrees;
            }
        }
    }
}