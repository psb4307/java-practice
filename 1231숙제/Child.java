package com.ohgiraffers.section02.protect;

import com.ohgiraffers.section02.finalkeyword.SuperClass;

public class Child extends SuperClass {

    public void method(){
        test3();  // protected 는 같은 클래스 + 상속 관계에서만 사용 가능
    }
}
