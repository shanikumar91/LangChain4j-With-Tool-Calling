package com.example.tools;

import dev.langchain4j.agent.tool.Tool;

public class Calculator {
    @Tool
    int add(int a, int b) {
        System.out.println("Addition of the two numbers");
        return a + b;
    }
    @Tool
    int subtraction(int a, int b) {
        System.out.println("Subtraction of the two numbers");
        return a - b;
    }
    @Tool
    int multiply(int a, int b) {
        System.out.println("Multiplication of the two numbers");
        return a * b;
    }
    @Tool
    int division(int a, int b) {
        System.out.println("Division of the two numbers");
        return a / b;
    }
}
