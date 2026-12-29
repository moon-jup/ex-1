package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.ClawSystem;
import frc.robot.subsystems.ElevatorSystem;

public class OpenClaw extends Command {
    private ClawSystem system;

    public OpenClaw(ClawSystem system) {
        this.system = system;
        addRequirements(system);
    }

    @Override
    public void initialize()
    {
        system.open();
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
        return system.isFullyOpen();
    }
}
