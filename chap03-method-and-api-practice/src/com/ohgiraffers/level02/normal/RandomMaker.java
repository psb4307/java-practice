package com.ohgiraffers.level02.normal;

import java.util.Random;

public class RandomMaker {
    public void testSimpleRandom() {
        double num = Math.random();
        System.out.println(num);

        Random random = new Random();
        int a = random.nextInt(100)+1;
        System.out.println("1 ~ 100 사이의 난수 : " + a);
        int b = random.nextInt(10) +51;
        System.out.println("50부터 60까지 난수 : " + b);


    }




}
