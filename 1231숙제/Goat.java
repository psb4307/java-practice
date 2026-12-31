package com.ohgiraffers.section01.polymorphism;

public class Goat extends Animal{
    @Override
    public void eat() {
        System.out.println("염소는 풀뜯어먹습니다 ~~");
    }

    @Override
    public void move() {
        System.out.println("염소는 민첩하게 움직입니다");
    }

    @Override
    public void sleep() {
        System.out.println("염소는 옆으로 누워서 ZzZz");
    }
    public void heading() {
        System.out.println("박치기 빵");
    }
}
