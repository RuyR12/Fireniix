package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;

import java.util.List;

@TeleOp(name="Fireniix: Control Maestro FINAL", group="Principal")
public class Fire extends OpMode {

    // HARDWARE
    private DcMotor motorIzquierdo, motorDerecho; // Control 1
    private DcMotor lanzador, recolector;         // Control 2

    // VISIÓN Para la camara
    private AprilTagProcessor aprilTag;
    private VisionPortal visionPortal;

    // CONTROL Y CÁLCULOS
    private ElapsedTime timer = new ElapsedTime();
    private double ultimaPosicionLanzador = 0, ultimoTiempo = 0;
    final double TICKS_POR_REVOLUCION = 288; // Ajustar a 560 si es HD Hex con caja 20:1 PReguntar este paso

    double potenciaCalculada = 0.3; // Potencia base inicial

    @Override
    public void init() {
        // Mapeo (Asi debo ponerlos, que estos nombres coincidan en tu Driver Hub)
        motorIzquierdo = hardwareMap.get(DcMotor.class, "motor1");
        motorDerecho = hardwareMap.get(DcMotor.class, "motor2");
        lanzador = hardwareMap.get(DcMotor.class, "lanzador");
        recolector = hardwareMap.get(DcMotor.class, "recolector");

        // Direcciones
        motorIzquierdo.setDirection(DcMotor.Direction.FORWARD);
        motorDerecho.setDirection(DcMotor.Direction.REVERSE);
        lanzador.setDirection(DcMotor.Direction.FORWARD);
        recolector.setDirection(DcMotor.Direction.FORWARD);

        // Frenado y Encoder
        motorIzquierdo.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        motorDerecho.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        lanzador.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        lanzador.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        // Configuración de Visión
        aprilTag = new AprilTagProcessor.Builder().build();
        visionPortal = new VisionPortal.Builder()
                .setCamera(hardwareMap.get(WebcamName.class, "Webcam 1"))
                .addProcessor(aprilTag)
                .build();

        timer.reset();
        telemetry.addData("Status", "Sistemas Fireniix Listos");
    }

    @Override
    public void loop() {
        // --- MANEJO CHASIS (Gamepad 1) ---
        motorIzquierdo.setPower(-gamepad1.left_stick_y);
        motorDerecho.setPower(-gamepad1.right_stick_y);

        // --- MANEJO RECOLECTOR (Gamepad 2 - Stick Izquierdo) ---
        recolector.setPower(-gamepad2.left_stick_y);

        // --- PROCESAMIENTO DE VISIÓN ---
        List<AprilTagDetection> detecciones = aprilTag.getDetections();
        boolean objetivoEnVista = false;

        for (AprilTagDetection detection : detecciones) {
            if (detection.metadata != null) {
                objetivoEnVista = true;
                double distancia = detection.ftcPose.range; // Distancia detectada

                // FÓRMULA CORREGIDA: Ajustada para que el cambio sea más notorio
                // Si estás a 60 pulgadas, la potencia será 1.0. Si estás a 30, será 0.5.
                potenciaCalculada = Range.clip(distancia / 60.0, 0.25, 0.8  );

                telemetry.addData(">> OBJETIVO", "DETECTADO");
                telemetry.addData(">> DISTANCIA", "%.2f in", distancia);
                break;
            }
        }

        if (!objetivoEnVista) {
            telemetry.addData(">> OBJETIVO", "NO DETECTADO (Buscando...)");
            // Mantiene la última potencia conocida o una base de 0.3
        }

        // --- DISPARO (Gamepad 2 - Gatillo Derecho) ---
        if (gamepad2.right_trigger > 0.1) {
            lanzador.setPower(potenciaCalculada);
        } else {
            lanzador.setPower(0);
        }

        // --- CÁLCULO DE RPM ---
        double tiempoActual = timer.seconds();
        double posicionActual = lanzador.getCurrentPosition();
        double deltaTicks = posicionActual - ultimaPosicionLanzador;
        double deltaTiempo = tiempoActual - ultimoTiempo;

        double rpm = 0;
        if (deltaTiempo > 0.05) { // Solo calcula si ha pasado suficiente tiempo
            rpm = (deltaTicks / TICKS_POR_REVOLUCION) / (deltaTiempo / 60.0);
            ultimaPosicionLanzador = posicionActual;
            ultimoTiempo = tiempoActual;
        }

        // --- TELEMETRÍA FINAL ---
        telemetry.addData("POTENCIA APLICADA", "%.2f", potenciaCalculada);
        telemetry.addData("RPM LANZADOR", "%.0f", Math.abs(rpm));
        telemetry.update();
    }

    @Override
    public void stop() {
        if (visionPortal != null) visionPortal.close();
    }
}