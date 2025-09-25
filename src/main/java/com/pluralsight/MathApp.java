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
        float pi=3.14f;
        System.out.println("Q-3:"+(pi*radius*radius));

        //        question-4
        double num=5;
        System.out.println("Q-4:"+Math.sqrt(num));



    }
}
