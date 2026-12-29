package frc.robot;

import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import edu.wpi.first.wpilibj2.command.button.CommandGenericHID;
import frc.robot.commands.*;
import frc.robot.subsystems.ClawSystem;
import frc.robot.subsystems.ElevatorSystem;

public class Robot extends TimedRobot {
    private ElevatorSystem elevator;
    private ClawSystem claw;
    private CommandGenericHID hid;

    @Override
    public void robotInit() {
        elevator = new ElevatorSystem();
        claw = new ClawSystem();
        hid = new CommandGenericHID(0);

        elevator.setDefaultCommand(new KeepElevatorInPlace(elevator));
        hid.button(1).whileTrue(new RaiseElevator(elevator));
        hid.button(2).whileTrue(new LowerElevator(elevator));
        hid.button(3).onTrue(new OpenClaw(claw));
        hid.button(4).onTrue(new CloseClaw(claw));
    }

    @Override
    public void robotPeriodic() {
        CommandScheduler.getInstance().run();
    }

    @Override
    public void simulationInit() {

    }

    @Override
    public void simulationPeriodic() {

    }

    @Override
    public void disabledInit() {

    }

    @Override
    public void disabledPeriodic() {

    }

    @Override
    public void disabledExit() {

    }

    @Override
    public void teleopInit() {
        elevator.raise();
    }

    @Override
    public void teleopPeriodic() {

    }

    @Override
    public void teleopExit() {
        elevator.lower();
    }

    @Override
    public void autonomousInit() {

    }

    @Override
    public void autonomousPeriodic() {

    }

    @Override
    public void autonomousExit() {

    }

    @Override
    public void testInit() {

    }

    @Override
    public void testPeriodic() {

    }

    @Override
    public void testExit() {

    }
}
