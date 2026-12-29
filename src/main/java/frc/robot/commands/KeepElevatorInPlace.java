package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.ElevatorSystem;

public class KeepElevatorInPlace extends Command {
    private ElevatorSystem system;

    public KeepElevatorInPlace(ElevatorSystem system) {
        this.system = system;
        addRequirements(system);
    }

    @Override
    public void initialize()
    {
        system.stay();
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
