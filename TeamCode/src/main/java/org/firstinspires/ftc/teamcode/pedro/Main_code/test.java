package org.firstinspires.ftc.teamcode.pedro.Main_code;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class test extends OpMode {
    flower flower = new flower();
    centerControl center = new centerControl();
    Intake intake = new Intake();

    boolean test=false;

    @Override
    public void init() {
        intake.intt(hardwareMap,"ds","im","framp");
        center.intt(hardwareMap,"gs","lfg","rfg");
        intake.set_ball_munber(0);
        center.shooter_gate(false);

    }

    @Override
    public void loop() {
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
