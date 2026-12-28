package com.ohgiraffers.section02.encapsulation.problem2;

public class Monster {
    /* name 필드명을 수정(유지보수) 해야하는 상황이 발생했다고 가정 */

    // 속성
    // String name;
    String kinds; // 기존의 name을 직접 접근하던 코드에서 모두 오류 발생함
    int hp;
    /* 변수명이 name 인거 다아ㅣ아아아아ㅏ아 바꿔야 함 */
    // 기능
    public void setHP(int hp){ // 얘 hp랑 위에 hp랑 다른거다
        if(hp>0){
            /* this 참조 변수 : 만들어진 인스턴스의 주소를 저장하는 참조 변수
            *  - 생성된 객체가 자신을 참조할 때  사용
            * */
            this.hp = hp; // 속성 hp = 기능 hp 라고 하고 싶음.
            System.out.println("양수 값이 입력되어 몬스터의 체력을 입력값으로 변경");
        }else{
            this.hp = 0;
            System.out.println("0 이하의 값이 입력되어 몬스터의 체력을 0으로 변경");
        }

    }
    public void setInfo(String info){
        this.kinds = info;
    }
    public String getInfo() {
        return this.kinds;
    }

}
