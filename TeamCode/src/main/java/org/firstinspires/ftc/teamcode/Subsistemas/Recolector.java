package org.firstinspires.ftc.teamcode.Subsistemas; //

import com.qualcomm.robotcore.hardware.DcMotor; //
import com.qualcomm.robotcore.hardware.HardwareMap; //

public class Recolector { //
    private DcMotor recolector; //

    public void init(HardwareMap hwMap) { //
        recolector = hwMap.get(DcMotor.class, "recolector"); //
        recolector.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE); //
    }

    public void succionar(double potencia) { //
        recolector.setPower(potencia); //
    }

    public void detener() { //
        recolector.setPower(0); //
    }
}