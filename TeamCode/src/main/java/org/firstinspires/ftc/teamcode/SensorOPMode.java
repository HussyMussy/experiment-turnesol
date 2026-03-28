package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class SensorOPMode extends LinearOpMode {
    ColorSensor sensor;
    ColorSensor.Colors currentColor;
    String substanceType;

    @Override
    public void runOpMode() throws InterruptedException{
        sensor = new ColorSensor(hardwareMap);

        waitForStart();
        while(opModeIsActive()) {
            currentColor = sensor.getColor();
            substanceType = currentColor.substance;

            telemetry.addData("Tipul de substanta", substanceType);

            telemetry.update();
        }
    }
}
