package com.ohgiraffers.section01.polymorphism;

public class Rabbit extends Animal{
    @Override
    public void eat() {
        System.out.println("토끼는 당근먹어요");
    }

    @Override
    public void move() {
        System.out.println("토끼는 기어다닙니더");
    }

    @Override
    public void sleep() {
        System.out.println("토끼는 웅크리고 자영");
    }
    public void jump() {
        System.out.println("깡총깡총");
    }
}
