package org.firstinspires.ftc.teamcode.Subsistemas; //

import com.qualcomm.robotcore.hardware.HardwareMap; //
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName; //
import org.firstinspires.ftc.vision.VisionPortal; //
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection; //
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor; //
import java.util.List; //

public class VisionFireniix { //
    public AprilTagProcessor aprilTag; //
    public VisionPortal visionPortal; //

    public void init(HardwareMap hwMap) { //
        aprilTag = new AprilTagProcessor.Builder().build(); //
        visionPortal = new VisionPortal.Builder() //
                .setCamera(hwMap.get(WebcamName.class, "Webcam 1")) //
                .addProcessor(aprilTag) //
                .build(); //
    }

    public double obtenerDistancia() { //
        List<AprilTagDetection> detecciones = aprilTag.getDetections(); //
        for (AprilTagDetection detection : detecciones) { //
            if (detection.metadata != null) { //
                return detection.ftcPose.range; //
            }
        }
        return -1; //
    }

    public void cerrar() { //
        if (visionPortal != null) visionPortal.close(); //
    }
}