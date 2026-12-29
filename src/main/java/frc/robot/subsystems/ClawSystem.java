package frc.robot.subsystems;

import com.revrobotics.spark.SparkLowLevel;
import com.revrobotics.spark.SparkMax;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.RobotMap;
import frc.robot.sim.ClawSim;

public class ClawSystem extends SubsystemBase {

    // THIS ENABLES THE SIMULATION TO WORK
    // TODO: UNCOMMENT
    private final ClawSim sim;
    private SparkMax motorLeft;
    private SparkMax motorRight;
    private DigitalInput openSwitch;
    private DigitalInput closedSwitch;

    public ClawSystem() {
        // THIS ENABLES THE SIMULATION TO WORK
        // TODO: UNCOMMENT
        motorLeft = new SparkMax(RobotMap.CLAW_LEFT_MOTOR_ID, SparkLowLevel.MotorType.kBrushed);
        motorRight = new SparkMax(RobotMap.CLAW_RIGHT_MOTOR_ID, SparkLowLevel.MotorType.kBrushed);
        openSwitch = new DigitalInput(RobotMap.CLAW_OPEN_SWITCH_PORT);
        closedSwitch = new DigitalInput(RobotMap.CLAW_CLOSED_SWITCH_PORT);
        sim = new ClawSim(motorLeft, motorRight);
    }

    public boolean isFullyOpen()
    {
        return openSwitch.get();
    }

    public boolean isFullyClosed()
    {
        return closedSwitch.get();
    }

    public void open()
    {
        motorLeft.set(-0.5);
        motorRight.set(0.5);
    }

    public void close()
    {
        motorLeft.set(0.5);
        motorRight.set(-0.5);
    }

    public void stop()
    {
        motorLeft.set(0);
        motorRight.set(0);
    }

    @Override
    public void simulationPeriodic() {
        // THIS ENABLES THE SIMULATION TO WORK
        // TODO: UNCOMMENT
        sim.update();
    }
}
