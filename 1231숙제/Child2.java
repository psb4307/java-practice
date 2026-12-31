package com.ohgiraffers.section02.protect;

import com.ohgiraffers.section02.finalkeyword.SuperClass;

public class Child2 {
    public void method(){
        SuperClass s = new SuperClass();

        // Chile2 클래스는 SuperClass 를 상속 받지 않아서
        // protected 접근 불가
        // private = only 같은 클래스
        // (default) = only 같은 패키지 ( 범위 하나 업 )
        // protected = private + 상속까지
        // public = 다
        s.test4();

    }

}
