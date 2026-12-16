package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "Zero Servouri", group = "TeleOp")
public class ZeroServouri extends OpMode {

    private Servo clawServo;
    private Servo gleznarightServo;
    private Servo gleznaleftServo;
    private Servo armrightServo;
    private Servo armleftServo;
    private Servo leftServo;
    private Servo rightServo;

    @Override
    public void init() {
        gleznarightServo = hardwareMap.get(Servo.class, "gleznarightServo");
        gleznaleftServo  = hardwareMap.get(Servo.class, "gleznaleftServo");
        armrightServo    = hardwareMap.get(Servo.class, "armrightServo");
        armleftServo     = hardwareMap.get(Servo.class, "armleftServo");
        rightServo       = hardwareMap.get(Servo.class, "rightServo");
        leftServo        = hardwareMap.get(Servo.class, "leftServo");
        clawServo        = hardwareMap.get(Servo.class, "claw");

        gleznarightServo.setPosition(0.5);
        gleznaleftServo.setPosition(0.5);
        armrightServo.setPosition(0.5);
        armleftServo.setPosition(0.5);
        rightServo.setPosition(0.5);
        leftServo.setPosition(0.5);
        clawServo.setPosition(0.5);

        telemetry.addData("Status", "Toate servourile sunt la 0.5");
        telemetry.update();
    }

    @Override
    public void loop() {
        gleznarightServo.setPosition(0.5);
        gleznaleftServo.setPosition(0.5);
        armrightServo.setPosition(0.5);
        armleftServo.setPosition(0.5);
        rightServo.setPosition(0.5);
        leftServo.setPosition(0.5);
        clawServo.setPosition(0.5);

        telemetry.addData("Status", "Se mentin la 0.5");
        telemetry.update();
    }
}