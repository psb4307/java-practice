package com.ohgiraffers.section02.encapsulation.problem3;

public class Application1 {
    public static void main(String[] args) {
        Person person = new Person();

        person.name = "홍길동";
        person.age = 20;

        System.out.println("name : " + person.name);
        System.out.println("age : " + person.age);

    }
}
