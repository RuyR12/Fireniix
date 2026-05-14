package org.firstinspires.ftc.teamcode.Subsistemas; //

import com.qualcomm.robotcore.hardware.DcMotor; //
import com.qualcomm.robotcore.hardware.HardwareMap; //
import com.seattlesolvers.solverslib.command.SubsystemBase;  // Esta
public class Chassis extends SubsystemBase { // Esta
    public DcMotor motorIzquierdo, motorDerecho; //
//Ticks por metro, distancia de llantas, reduccion para ticks por metro 28
    public Chassis (HardwareMap hwMap) { // Esta
        motorIzquierdo = hwMap.get(DcMotor.class, "motor1"); //
        motorDerecho = hwMap.get(DcMotor.class, "motor2"); //

        motorIzquierdo.setDirection(DcMotor.Direction.FORWARD); //
        motorDerecho.setDirection(DcMotor.Direction.REVERSE); //

        motorIzquierdo.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE); //
        motorDerecho.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE); //
    //Imu odometria diferencial orientacion de usbs Cambiar la orientacion fisica el control hub en el robot
    }
//Poner velocidad angular y lineal
    public void mover(double izquierda, double derecha) { //
        motorIzquierdo.setPower(izquierda); //
        motorDerecho.setPower(derecha); //
    }
    // Distancia izquierda, distancia derecha
    // Pose 2D
    // Reset IMU
}