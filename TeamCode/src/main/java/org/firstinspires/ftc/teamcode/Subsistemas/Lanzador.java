package org.firstinspires.ftc.teamcode.Subsistemas; //

import com.qualcomm.robotcore.hardware.DcMotor; //
import com.qualcomm.robotcore.hardware.HardwareMap; //

public class Lanzador { //
    private DcMotor lanzador; //
    private final double TICKS_POR_REVOLUCION = 288; //

    public void init(HardwareMap hwMap) { //
        lanzador = hwMap.get(DcMotor.class, "lanzador"); //
        lanzador.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER); //
        lanzador.setMode(DcMotor.RunMode.RUN_USING_ENCODER); //
        lanzador.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT); //
    }

    public void setPotencia(double potencia) { //
        lanzador.setPower(potencia); //
    }

    public double getPosicion() { //
        return lanzador.getCurrentPosition(); //
    }

    public double calcularRPM(double deltaTicks, double deltaTiempo) { //
        if (deltaTiempo > 0) { //
            return (deltaTicks / TICKS_POR_REVOLUCION) / (deltaTiempo / 60.0); //
        }
        return 0; //
    }
}