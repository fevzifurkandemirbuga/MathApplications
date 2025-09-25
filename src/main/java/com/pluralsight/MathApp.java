package com.pluralsight;

public class MathApp {
    public static void main(String[] args) {

//        question-1
        int garySalary=20000;
        int bobSalary=40000;
        int highestSalary=Math.max(garySalary,bobSalary);
        System.out.println("Q-1:"+highestSalary);

//        question-2
        int carPrice=6500;
        int truckPrice=40000;
        System.out.println("Q-2:"+Math.min(carPrice,truckPrice));

//        question-3
        float radius=7.25f;
        float pi=(float) Math.PI;
        System.out.println("Q-3:"+(pi*radius*radius));

        //        question-4
        double num=5;
        System.out.println("Q-4:"+Math.sqrt(num));

        //        question-5
        int x1=5,y1=10;
        int x2=85,y2=50;


        int x=Math.abs(x1-x2),y=Math.abs(y1-y2);

        double hypotenuse=Math.sqrt((x*x)+(y*y));

        System.out.println("Q-5"+hypotenuse);

//        question-6
        float number=-3.8f;
        System.out.println("Q-6"+Math.abs(number));

        //        question-7
        double random=Math.random();
        System.out.println("Q-7:"+random);

        //        question-8
        int day=24;
        int minInDays=day*24*60;
        System.out.println("Q-8:"+minInDays);

//        bonus
        int miliSecondsInMinute=minInDays*60*60;
        System.out.println("Q-8 Bonus:"+miliSecondsInMinute);


    }
}
