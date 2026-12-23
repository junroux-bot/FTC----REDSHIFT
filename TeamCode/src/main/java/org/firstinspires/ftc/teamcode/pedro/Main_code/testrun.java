package org.firstinspires.ftc.teamcode.pedro.Main_code;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

// R1 intake L2 output ball X = shooter gate option = framp open&close
//some of the servo value need to change cuz didnt tested before cth:the framp servo
@TeleOp
public class testrun extends OpMode {

    Motor_Setup drive = new Motor_Setup();
    Intake intake = new Intake();
    centerControl control = new centerControl();

    boolean R1 = false;
    boolean runing = false;

    @Override
    public void init() {
        drive.init(hardwareMap,"fl","bl","fr","br");
        control.intt(hardwareMap,"gs","lfg","rfg");
        intake.intt(hardwareMap,"ss","im","framp");
        intake.setOveride(true);

    }

    @Override
    public void loop() {
        drive.drive(-gamepad1.left_stick_y,gamepad1.left_stick_x,gamepad1.right_stick_x);
        if(gamepad1.left_bumper){
            intake.intake(true);
        } else if (gamepad1.right_bumper) {
            intake.output(true);
        }else {
            intake.intake(false);
        }

        if(gamepad1.a){
            control.shooter_gate(true);
        }else {
            control.shooter_gate(false);
        }

        if (gamepad1.optionsWasPressed()) {
            runing = !runing;
            if (runing) {
                intake.flower_gate(true);  // Open
            } else {
                intake.flower_gate(false); // Close
            }
        }

    }
}
