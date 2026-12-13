// Odometry.java
package frc.robot.subsystems;

import org.wpilib.math.geometry.Pose2d;
import org.wpilib.math.geometry.Rotation2d;
import org.wpilib.math.kinematics.DifferentialDriveOdometry;

public class Odometry {
    private final GyroIO gyro;
    private final EncoderIO leftEncoder;
    private final EncoderIO rightEncoder;
    private final DifferentialDriveOdometry odometry;

    public Odometry(GyroIO gyro, EncoderIO leftEncoder, EncoderIO rightEncoder, Pose2d initialPose) {
        this.gyro = gyro;
        this.leftEncoder = leftEncoder;
        this.rightEncoder = rightEncoder;
        this.odometry = new DifferentialDriveOdometry(
                gyro.getRotation(),
                leftEncoder.getDistanceMeters(),
                rightEncoder.getDistanceMeters(),
                initialPose);
    }

    /** Her döngüde (robotPeriodic) bir kez çağrılmalı. */
    public void update() {
        odometry.update(
                gyro.getRotation(),
                leftEncoder.getDistanceMeters(),
                rightEncoder.getDistanceMeters());
    }

    /** Tahmin edilen robot konumu (metre, saha koordinatları). */
    public Pose2d getPose() {
        return odometry.getPose();
    }

    /** Robotu verilen konumda kabul eder. Gyro/encoder sıfırlandıktan SONRA çağır. */
    public void resetPose(Pose2d pose) {
        odometry.resetPosition(
                gyro.getRotation(),
                leftEncoder.getDistanceMeters(),
                rightEncoder.getDistanceMeters(),
                pose);
    }

    /** Konumu koruyup yön referansını gyro'ya yeniden hizalar (gyro.zero() sonrası). */
    public void resyncHeading() {
        Pose2d p = getPose();
        resetPose(new Pose2d(p.getTranslation(), p.getRotation()));
    }
}
