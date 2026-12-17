package org.firstinspires.ftc.teamcode.pedro.Main_code;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp
public class testrun extends OpMode {
    Motor_Setup drive = new Motor_Setup();
    private DcMotorEx intake ;
    centerControl control = new centerControl();

    @Override
    public void init() {
        drive.init(hardwareMap,"fl","bl","fr","br");
        control.intt(hardwareMap,"gs","lfg","rfg");
        intake=hardwareMap.get(DcMotorEx.class,"im");
        intake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

    }

    @Override
    public void loop() {
        drive.drive(-gamepad1.left_stick_y,gamepad1.left_stick_x,gamepad1.right_stick_x);
        if(gamepad1.left_bumper){
            intake.setPower(1);
        } else if (gamepad1.right_bumper) {
            intake.setPower(-1);
        }else {
            intake.setPower(0);
        }

        if(gamepad1.a){
            control.shooter_gate(true);
        }else {
            control.shooter_gate(false);
        }

        telemetry.addData("intake current",intake.getCurrent(CurrentUnit.MILLIAMPS));
    }
}
