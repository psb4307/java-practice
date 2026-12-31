package com.ohgiraffers.section02.finalkeyword;

public class SuperClass {
    // public final class SuperClass <<< 그냥 클래스 통으로 final로 만들어버려
    /* protected 접근 제어자
    *  - 같은 패키지 + 상속 관계까지 범위
    *
    * (default) 접근 제어자
    *  - 같은 패키지 범위
    *  - 괄호씌운건 그냥 쓰지 마라는 뜻. (없는게 있는거다)
    * */
    private void test1(){}
    void test2(){} // 접근제어자 default 는 안쓰는게 쓰는거댜
    protected void test3(){}
    public void test4(){}

    /* final 메서드 확인  << 노션에 없다..
    *  final 메서드 == 오버라이딩 */
    public void methodA(){}
    public final void methodB(){}
        // ^^^ 이거 마지막이니까 오버라이드 하지 마! . 대 끊어버리겟다

}
