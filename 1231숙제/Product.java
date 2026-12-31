package com.ohgiraffers.section03.interfaceimplements;
/* 부모 클래스 - 상속(extends) - 자식 클래스
*  부모 인터페이스 - 상속(implements) - 자식 클래스
*  부모 인터페이스 - **상속(extends)** - 자식 인터페이스
*  부모 클래스 - 얜 상속 안됨 cuz 인터페이스는 미완성된거 받아야 하는데 부모가 이미 클래스임 - 자식 인터페이스
*
*  - 클래스는 단일 상속만 가능
*  - 인터페이스는 다중 상속도 가능
* */


public class Product extends Object implements interProduct, java.io.Serializable{
                    // ^^^implements보다 앞에 와야 함    // ^^^^ 다중상속

    @Override
    public void nonStaticMethod() {

    }

    @Override
    public void abstMethod() {

    }
}
