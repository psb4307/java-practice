package com.ohgiraffers.section03.interfaceimplements;

/* 인터페이스 */
public interface interProduct {

    // 상수형 필드 ( public static final 을 작성하지 않아도 자동으로 붙음 )
    public static final int MAX_NUM = 100;
    int MIN_NUM = 0;
    // 생성자는 가질 수 없다 !! cuz 추상적인(미완성된) 것들만 만들 수 있음.
//  public InterProduct(){}
    // 추상 메서드 ( 묵시적으로 모든 메서드는 public abstract )
    public abstract void nonStaticMethod();
    void abstMethod();

    /* jdk 1.8(java 8)에서 추가된 기능 */
    /* 1) static 메서드 선언, 정의가 ㄱㄴㄱㄴ */
    public static void staticMethod(){
        System.out.println("InterProduct에 정의된 staticMethod()");
    }

    /* 2) defalut 메서드 선언 및 정의 ㄱㄴㄱㄴ
    *  - default 라는 키워드를 명시해야 함
    *  - non-static 메서드만 가능
    *  - 오버라이딩이 강제되지 않는다 << abstract 가 아니기 때무네
    *  */
    public default void defaultMethod(){
        System.out.println("InterProduct에 정의된 defaultMethod()");
    }
}
