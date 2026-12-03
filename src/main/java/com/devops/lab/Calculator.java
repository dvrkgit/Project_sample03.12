package com.devops.lab;

/** Basic calculator used for Maven/JUnit/JaCoCo/SonarQube teaching labs. */
public class Calculator {
    public int add(int a, int b) { return a + b; }
    public int subtract(int a, int b) { return a - b; }
    public int multiply(int a, int b) { return a * b; }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero");
        }
        return (double) a / b;
    }

    public boolean isEven(int number) { return number % 2 == 0; }
    public int max(int a, int b) { return a > b ? a : b; }
}
