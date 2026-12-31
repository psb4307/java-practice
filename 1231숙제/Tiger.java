package com.ohgiraffers.section01.polymorphism;

public class Tiger extends Animal{

    @Override
    public void eat() {
        System.out.println("호랑이는 고기를 먹는답니다");
    }

    @Override
    public void move() {
        System.out.println("호랑이는 위엄있게 움직입니다");
    }

    @Override
    public void sleep() {
        System.out.println("호랑이는 드르렁슨");
    }
    public void bite(){
        System.out.println("호랑이는 물어뜯기를 사용했다!");
    }
}
