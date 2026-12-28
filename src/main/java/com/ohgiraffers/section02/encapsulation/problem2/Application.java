package com.ohgiraffers.section02.encapsulation.problem2;

public class Application {
    /* 객체의 필드에 직접 접근하면 발생하는 유 지 보 수 문제점 */
    public static void main(String[] args) {
        Monster monster1 = new Monster();
        // monster1.name = "드라큘라";  // Monster 객체의 필드에 직접 접근
        monster1.setInfo("드라큘라");   // 간접 접근
        monster1.hp = 200;

        //System.out.println("monster1 name= " + monster1.name); // 직접
        System.out.println("monster1 name= " + monster1.getInfo()); // 간접
        System.out.println("monster1 hp = " + monster1.hp);
        Monster monster2 = new Monster();
        monster2.setInfo("프랑켄슈타인");
        // monster2.name = "프랑켄슈타인";  // 얘도
        monster2.setHP(300); // Monster 객체의 필드에 간접 접근

        Monster monster3 = new Monster();
        monster3.setInfo("미이라");
        System.out.println("monster3 naem : " +monster3.getInfo());
        // monster3.name = "미이라";      // 얘도
        // monster3.hp = 400;

        monster3.setHP(-400); // Monster 객체의 필드에 간접 접근하는 방법

        //System.out.println("monster1 name : " + monster1.name);
        System.out.println("monster1 hp : " + monster1.hp);
        //System.out.println("monster2 name : " + monster2.name);
        System.out.println("monster2 hp : " + monster2.hp);
        //System.out.println("monster3 name : " + monster3.name);
        System.out.println("monster3 hp : " + monster3.hp);

    }


}
