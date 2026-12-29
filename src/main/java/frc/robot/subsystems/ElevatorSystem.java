package frc.robot.subsystems;

import com.revrobotics.spark.SparkLowLevel;
import com.revrobotics.spark.SparkMax;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.RobotMap;
import frc.robot.sim.ElevatorSim;

public class ElevatorSystem extends SubsystemBase {

    // THIS ENABLES THE SIMULATION TO WORK
    // TODO: UNCOMMENT
    private final ElevatorSim sim;
    private SparkMax motor;

    public ElevatorSystem() {
        // THIS ENABLES THE SIMULATION TO WORK
        // TODO: UNCOMMENT
        motor = new SparkMax(RobotMap.ELEVATOR_MOTOR_ID, SparkLowLevel.MotorType.kBrushed);
        sim = new ElevatorSim(motor);
    }

    public void raise()
    {
        motor.set(0.5);
    }

    public void lower()
    {
        motor.set(-0.2);
    }

    public void stay()
    {
        motor.set(0.1);
    }

    public void stop()
    {
        motor.set(0);
    }

    @Override
    public void simulationPeriodic() {
        // THIS ENABLES THE SIMULATION TO WORK
        // TODO: UNCOMMENT
        sim.update();
    }
}
