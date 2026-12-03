package com.devops.lab;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class CalculatorTest {
    private Calculator calculator;

    @Before
    public void setUp() { calculator = new Calculator(); }

    @Test public void addPositiveNumbers() { assertEquals(5, calculator.add(2, 3)); }
    @Test public void addNegativeNumbers() { assertEquals(-5, calculator.add(-2, -3)); }
    @Test public void addZero() { assertEquals(7, calculator.add(7, 0)); }
    @Test public void subtract() { assertEquals(1, calculator.subtract(3, 2)); }
    @Test public void multiply() { assertEquals(12, calculator.multiply(3, 4)); }
    @Test public void multiplyByZero() { assertEquals(0, calculator.multiply(100, 0)); }
    @Test public void divide() { assertEquals(2.5, calculator.divide(5, 2), 0.0001); }
    @Test(expected = ArithmeticException.class)
    public void divideByZeroThrowsException() { calculator.divide(5, 0); }
    @Test public void evenNumberReturnsTrue() { assertTrue(calculator.isEven(8)); }
    @Test public void oddNumberReturnsFalse() { assertFalse(calculator.isEven(7)); }
    @Test public void maxReturnsLargerFirstArgument() { assertEquals(9, calculator.max(9, 4)); }
    @Test public void maxReturnsLargerSecondArgument() { assertEquals(9, calculator.max(4, 9)); }
    @Test public void maxEqualValues() { assertEquals(5, calculator.max(5, 5)); }
}
