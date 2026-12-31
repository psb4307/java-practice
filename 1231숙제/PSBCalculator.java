package com.ohgiraffers.section03.interfaceimplements;

public class PSBCalculator implements Calculator{
    @Override
    public int plus(int num1, int num2) {
        return num1 + num2;
    }

    @Override
    public int minus(int num1, int num2) {
        return num1 - num2 ;
    }

    @Override
    public int multiple(int num1, int num2) {
        return num1 * num2;
    }

    @Override
    public double divided(int num1, int num2) {
        return num1 / num2;
    }

    @Override
    public int mod(int num1, int num2) {
        return num1 % num2;
    }
}
