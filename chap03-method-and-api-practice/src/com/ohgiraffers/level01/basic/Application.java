package com.ohgiraffers.level01.basic;

import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("10이랑 20기입 : ");
        System.out.println("10이랑 20기입 : ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("10 + 20 = : " + Calculator.sumTwoNumber(a,b));
        System.out.println("10 - 5 = : " + Calculator.minusTwoNumber(a,b));
        System.out.println("10 * 5 = : " + Calculator.multiTwoNumber(a,b));
        System.out.println("10 / 5 = : " + Calculator.divideTwoNumber(a,b));


    }
}

