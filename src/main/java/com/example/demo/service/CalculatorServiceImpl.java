package com.example.demo.service;

public class CalculatorServiceImpl implements ICalculatorService{

    @Override
    public int add(int num1, int num2) {
        return Math.addExact(num1, num2);
    }    
}
