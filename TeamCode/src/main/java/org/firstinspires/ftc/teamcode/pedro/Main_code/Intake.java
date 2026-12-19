package org.firstinspires.ftc.teamcode.pedro.Main_code;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Intake {
    private DcMotorEx Intake_Motor;
    private DistanceSensor Intake_DistanceSensor;
    private Servo Intake_servo;
    double mun_ball;
    private boolean ballDetected;
    private boolean overide=false;

    public void intt(HardwareMap hwmap,String distance_ss,String Motor,String Servo){
        Intake_Motor=hwmap.get(DcMotorEx.class,Motor);
        Intake_Motor.setDirection(DcMotorSimple.Direction.FORWARD);
        Intake_DistanceSensor=hwmap.get(DistanceSensor.class,distance_ss);
        Intake_servo=hwmap.get(Servo.class,Servo);
        Intake_servo.setDirection(com.qualcomm.robotcore.hardware.Servo.Direction.REVERSE);
        mun_ball=0;
        ballDetected=false;

    }
    private double GetDistance(){
        return Intake_DistanceSensor.getDistance(DistanceUnit.MM);
    }
    public void intake(String mode) {
        if ("run".equalsIgnoreCase(mode)) {
            Intake_Motor.setPower(1.0);
        } else if ("stop".equalsIgnoreCase(mode)) {
            Intake_Motor.setPower(0.0);
        }
    }



    public void setOveride(boolean mode){
        overide=mode;
    }

    public void run(){
        if (mun_ball == 4 && !overide) {
            intake("stop");
        } else {
            intake("run");
            if (mun_ball < 3) {
                if (GetDistance() <= 94 && !ballDetected) {
                    mun_ball += 1;
                    ballDetected = true;
                } else if (GetDistance() > 94) {
                    ballDetected = false;
                }
            } else {
                if (Intake_Motor.getCurrent(CurrentUnit.MILLIAMPS) > 7000 && !ballDetected) {
                    ballDetected = true;
                    mun_ball += 1;
                } else {
                    ballDetected = false;
                }
            }
        }
    }

    public void reset(){
        mun_ball=0;
    }


    public void set_ball_munber(double num){
        mun_ball=num;

    }

    public void flower_gate(String state) {
        if ("open".equalsIgnoreCase(state)) {
            Intake_servo.setPosition(0);
        } else if ("close".equalsIgnoreCase(state)) {
            Intake_servo.setPosition(0.75);
        }
    }

    public double getMun_ball(){
        return mun_ball;
    }

}
