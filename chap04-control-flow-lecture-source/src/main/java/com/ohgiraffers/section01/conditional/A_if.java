package com.ohgiraffers.section01.conditional;

import java.util.Scanner;

public class A_if {
    /* if 문
     *
     *  [작성법]
     *  if (조건식){
     *    조건식이 true일 경우 수행할 코드;
     *  }
     *
     * */

    /**
     * if 단독 사용 시 흐름 확인
     */
    public void testSimpleIfStatement() {

        Scanner sc = new Scanner(System.in);

        System.out.print("정수 하나 입력 : ");
        int input = sc.nextInt();

        if (input % 2 == 0) {
            System.out.println("짝수입니다");

        }
        System.out.println("프로그램을 종료합니다");

    }

    public void testNestedIfStatement() {

        Scanner sc = new Scanner(System.in);

        System.out.println("정수 하나 입력 : ");
        int input = sc.nextInt();

        // 양의 정수인지 확인
        if (input > 0) {
            if (input % 2 != 0) {
                System.out.println("홀수입니다");
            }

        }
    }
}
