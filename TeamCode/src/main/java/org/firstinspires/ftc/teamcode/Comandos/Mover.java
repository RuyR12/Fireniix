package org.firstinspires.ftc.teamcode.Comandos;
import  org.firstinspires.ftc.teamcode.Subsistemas.Chassis;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.seattlesolvers.solverslib.command.CommandBase;

public class Mover extends CommandBase {
    private final Chassis chassis;
    private final gamepad driverGamepad;

    public Mover(Chassis chassis, Gamepad drivergamepad) {
        this.chassis = chassis;
        this.driverGamepad = driverGamepad;
    }

    @Override
    public void execute(){

    }

}
