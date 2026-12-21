package org.firstinspires.ftc.teamcode.pedro.Main_code;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class test extends OpMode {
    flower flower = new flower();
    centerControl center = new centerControl();
    Intake intake = new Intake();

    Motor_Setup drive = new Motor_Setup();

    boolean test=false;

    @Override
    public void init() {
        intake.intt(hardwareMap,"ds","im","framp");
        center.intt(hardwareMap,"gs","lfg","rfg");
        drive.init(hardwareMap,"fl","bl","fr","br");
        intake.set_ball_munber(0);
        center.shooter_gate(false);

    }

    @Override
    public void loop() {

        drive.drive(-gamepad1.left_stick_y,gamepad1.left_stick_x,gamepad1.right_stick_x);
        if (gamepad1.aWasPressed()){
            test=true;
        }
        if (test==true){
            intake.run();
        }

        if (gamepad1.bWasPressed()){
            test=false;
            intake.intake("stop");
        }

        if (gamepad1.left_bumper){
            intake.reset();
        }

        telemetry.addData("ball mun",intake.getMun_ball());

    }
}
