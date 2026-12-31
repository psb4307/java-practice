package com.ohgiraffers.section02.abstactclass;

/* 추상 클래스를 상속받으면 --> 오버라이딩 강제화 확인 */
public class SmartPhone extends Product{

    // 오버라이딩 강제화
    @Override
    public void abstMethod() {
        System.out.println("Product의 abstract()를 누가 SmartPhone이 오버라이딩햇다");

    }
}
