package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.Range;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@TeleOp(name = "Robotbeli", group = "TeleOp")
public class RobotBelit extends OpMode {

    private Servo clawServo;
    private Servo gleznarightServo;
    private Servo gleznaleftServo;
    private Servo armrightServo;
    private Servo armleftServo;
    private Servo leftServo;
    private Servo rightServo;
    private DcMotor rightDrive;
    private DcMotor leftDrive;

    private static final double GLEZNA_SPEED = 0.005;
    private static final double ARM_SPEED   = 0.005;
    private static final double BASE_SPEED  = 0.005;

    private static final double DEADZONE = 0.1;
    private static final double TRIGGER_THRESHOLD = 0.1;
    private static final double Drive_power = 0.3;
    private static final double Turn_power = 0.3;

    private double gleznaPos = 0.5;
    private double armPos = 0.5;
    private double basePos = 0.5;
    private double clawPos = 0.5;

    @Override
    public void init() {
        rightDrive = hardwareMap.get(DcMotor.class, "rightDrive");
        leftDrive = hardwareMap.get(DcMotor.class, "leftDrive");
        gleznarightServo = hardwareMap.get(Servo.class, "gleznarightServo");
        gleznaleftServo = hardwareMap.get(Servo.class, "gleznaleftServo");
        armrightServo = hardwareMap.get(Servo.class, "armrightServo");
        armleftServo = hardwareMap.get(Servo.class, "armleftServo");
        rightServo = hardwareMap.get(Servo.class, "rightServo");
        leftServo = hardwareMap.get(Servo.class, "leftServo");
        clawServo = hardwareMap.get(Servo.class, "claw");

        rightDrive.setDirection(DcMotorSimple.Direction.FORWARD);
        leftDrive.setDirection(DcMotorSimple.Direction.REVERSE);
        gleznarightServo.setDirection(Servo.Direction.FORWARD);
        gleznaleftServo.setDirection(Servo.Direction.REVERSE);
        armrightServo.setDirection(Servo.Direction.FORWARD);
        armleftServo.setDirection(Servo.Direction.REVERSE);
        rightServo.setDirection(Servo.Direction.FORWARD);
        leftServo.setDirection(Servo.Direction.REVERSE);

        gleznarightServo.setPosition(gleznaPos);
        gleznaleftServo.setPosition(gleznaPos);
        armrightServo.setPosition(armPos);
        armleftServo.setPosition(armPos);
        rightServo.setPosition(basePos);
        leftServo.setPosition(basePos);
        clawServo.setPosition(clawPos);

        telemetry.addData("Status", "Initializat");
        telemetry.update();
    }

    @Override
    public void loop() {
        double rightPower = 0;
        double leftPower = 0;
        String directie = "OPRIT";

        if (gamepad1.dpad_up) {
            leftPower = Drive_power;
            rightPower = Drive_power;
            directie = "INAINTE";
        } else if (gamepad1.dpad_down) {
            leftPower = -Drive_power;
            rightPower = -Drive_power;
            directie = "INAPOI";
        } else if (gamepad1.dpad_right) {
            leftPower = Turn_power;
            rightPower = -Turn_power;
            directie = "DREAPTA";
        } else if (gamepad1.dpad_left) {
            leftPower = -Turn_power;
            rightPower = Turn_power;
            directie = "STANGA";
        }
        leftDrive.setPower(leftPower);
        rightDrive.setPower(rightPower);

        clawPos = gamepad1.cross ? 1.0 : 0.5;
        clawServo.setPosition(clawPos);

        double input = -gamepad1.left_stick_y;
        if (Math.abs(input) > DEADZONE) {
            gleznaPos += input * GLEZNA_SPEED;
        }
        gleznaPos = Range.clip(gleznaPos, 0.0, 1.0);
        gleznarightServo.setPosition(gleznaPos);
        gleznaleftServo.setPosition(gleznaPos);

        if (gamepad1.left_bumper) {
            if (armPos < 0.65){
                armPos += ARM_SPEED;
            } else {
                telemetry.addData("Brat", "%.2f", "Pozitie maxima");
            }
        }
        if (gamepad1.left_trigger > TRIGGER_THRESHOLD) {
            armPos -= ARM_SPEED;
        }
        armPos = Range.clip(armPos, 0.0, 1.0);
        armrightServo.setPosition(armPos);
        armleftServo.setPosition(armPos);

        if (gamepad1.right_bumper) {
            if (basePos < 0.65) {
                basePos += BASE_SPEED;
            } else {
                telemetry.addData("Baza", "%.2f", "Pozitie maxima");
            }
        }
        if (gamepad1.right_trigger > TRIGGER_THRESHOLD) {
            basePos -= BASE_SPEED;
        }
        basePos = Range.clip(basePos, 0.0, 1.0);
        leftServo.setPosition(basePos);
        rightServo.setPosition(basePos);

        if (clawPos == 1.0) {
            telemetry.addData("Gheara", "DESCHISA");
        } else if (clawPos == 0.5) {
            telemetry.addData("Gheara", "INCHISA");
        }
        telemetry.addData("Glezna", "%.2f", gleznaPos);
        telemetry.addData("Brat", "%.2f", armPos == 0.65 ? "Pozitie maxima" : armPos);
        telemetry.addData("Baza", "%.2f", basePos == 0.65 ? "Pozitie maxima" : basePos);
        telemetry.addData("Directie:", directie);
        telemetry.addData("Putere stanga:", "%.2f", leftPower);
        telemetry.addData("Putere dreapta:", "%.2f", rightPower);
        telemetry.update();
    }
}