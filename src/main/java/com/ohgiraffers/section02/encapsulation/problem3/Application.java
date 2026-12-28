package com.ohgiraffers.section02.encapsulation.problem3;

public class Application {
    public static void main(String[] args) {
        Monster monster1 = new Monster();
        monster1.setInfo("드라큘라");
        monster1.setHP(200);
        //monster1. = 300;

        System.out.println("monster1 name= " + monster1.getInfo());
        System.out.println("monster1 hp = " + monster1.getHp());
        Monster monster2 = new Monster();
        monster2.setInfo("프랑켄슈타인");
        monster2.setHP(300);

        Monster monster3 = new Monster();
        monster3.setInfo("미이라");
        System.out.println("monster3 naem : " +monster3.getInfo());
        // monster3.name = "미이라";      // 얘도
        // monster3.hp = 400;

        monster3.setHP(-400); // Monster 객체의 필드에 간접 접근하는 방법

        System.out.println("monster1 name : " + monster1.getInfo());
        System.out.println("monster1 hp : " + monster1.getHp());
        System.out.println("monster2 name : " + monster2.getInfo());
        System.out.println("monster2 hp : " + monster2.getHp());
        System.out.println("monster3 name : " + monster3.getInfo());
        System.out.println("monster3 hp : " + monster3.getHp());

    }


}
