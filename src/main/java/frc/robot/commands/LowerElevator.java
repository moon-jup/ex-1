package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.ElevatorSystem;

public class LowerElevator extends Command {
    private ElevatorSystem system;

    public LowerElevator(ElevatorSystem system) {
        this.system = system;
        addRequirements(system);
    }

    @Override
    public void initialize()
    {
        system.lower();
    }

    @Override
    public void execute()
    {

    }

    @Override
    public void end(boolean wasInterrupted)
    {
        system.stop();
    }

    @Override
    public boolean isFinished()
    {
        return false;
    }
}
