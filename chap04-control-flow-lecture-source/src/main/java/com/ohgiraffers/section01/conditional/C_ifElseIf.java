package com.ohgiraffers.section01.conditional;

import java.util.Scanner;

public class C_ifElseIf {

    public void testIfElseIfStatement(){
        Scanner sc = new Scanner(System.in);
        System.out.print("학생 이름 : ");
        String name = sc.nextLine();

        System.out.println("학생 성적 : ");
        int score = sc.nextInt();

        String grade = ""; // 빈 문자열도 문자열이다 쫌. 선언 및 초기화 햇슴, 여기에 등급 저장할 예정

        if (score>=90){
            grade = "A";
        }else if(score >= 80){
            grade = "B";
        } else if (score >= 70) {
            grade = "C";
        }else if (score >=60) {
            grade = "D";
        }else{
            grade = "F";
        }
        System.out.println("name : " +name);
        System.out.println("score : " + score);
        System.out.println("grade : " +grade);

    }
    /* 중첩 if - A+, B+, C+, D+ 까지 추가해보기 */
    public void testNestedIfElseIfStatement(){
        Scanner sc = new Scanner(System.in);
        System.out.print("학생 이름 : ");
        String name = sc.nextLine();

        System.out.println("학생 성적 : ");
        int score = sc.nextInt();

        String grade = ""; // 빈 문자열도 문자열이다 쫌. 선언 및 초기화 햇슴, 여기에 등급 저장할 예정

        // 중괄호를 생략하게 되면? 다음 한 줄(;까지)를 if 구문으로 취급한다
        if (score>=95){
            grade = "A+";
        }else if(score >= 90){
            grade = "A";
        } else if (score >= 85) {
            grade = "B+";
        }else if (score >=80) {
            grade = "B";
        }else if (score >= 75){
            grade = "C+";
        }else if (score >= 70){
            grade = "C";
        }else{
            grade = "D";
        }
        System.out.println("name : " +name);
        System.out.println("score : " + score);
        System.out.println("grade : " +grade);

    }


}
