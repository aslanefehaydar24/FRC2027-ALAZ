
package frc.robot.subsystems;

import org.wpilib.math.geometry.Rotation2d;

/**
 * Donanım gerektirmeyen sanal gyro.
 */
public class GyroIOSim implements GyroIO {

    private double headingRad = 0.0;

    /**
     * Açısal hız ve geçen süreye göre açıyı günceller.
     */
    public void update(
        double angularVelocityRadPerSec,
        double dtSeconds
    ) {
        headingRad += angularVelocityRadPerSec * dtSeconds;
    }

    @Override
    public Rotation2d getRotation() {
        return new Rotation2d(headingRad);
    }

    @Override
    public void zero() {
        headingRad = 0.0;
    }
}
