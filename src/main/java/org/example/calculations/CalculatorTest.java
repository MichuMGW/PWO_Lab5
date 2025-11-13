package org.example.calculations;
import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.DynamicTest.dynamicTest;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import org.junit.Assert;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Arrays;
import java.util.stream.Stream;

class CalculatorTest {
    Calculator calculator;
    @BeforeEach
    void init() {
        calculator = new Calculator();
    }
    //Mnożenie
    @Test
    @DisplayName("Multiplication of calculator")
    void testMultiply() {
        assertEquals(10, calculator.multiply(2, 5),
                "Multiplication should work");
    }

    @RepeatedTest(10)
    @DisplayName("Ensure correct multiplication by zero")
    void testMultiplicationByZero() {
        assertEquals(0, calculator.multiply(0, 10),
                "Multiplication by zero should be zero");
        assertEquals(0, calculator.multiply(1, 0),
                "Multiplication by zero should be zero");
    }

    @RepeatedTest(10)
    @DisplayName("Ensure correct multiplication by one")
    void testMultiplicationByOne() {
        assertEquals(10, calculator.multiply(1, 10),
                "Multiplication ten by one should be ten");
        assertEquals(5, calculator.multiply(1, 5),
                "Multiplication five by one should be five");
    }

    //Dzielenie
    @Test
    @DisplayName("Division of calculator")
    void testDivide() {
        assertEquals(10, calculator.multiply(2, 5),
                "Division should work");
    }

    @RepeatedTest(10)
    @DisplayName("Ensure correct division by zero")
    void testDivisionByZero() throws Calculator.DivisionByZeroException {
        assertThrows(Calculator.DivisionByZeroException.class, () -> {
                    calculator.divide(10, 0);
                });//???????
//        assertEquals(0, calculator.divide(1, 0),
//                "Division by zero should be zero");
    }

    @RepeatedTest(10)
    @DisplayName("Ensure correct division by one")
    void testDivisionByOne() throws Calculator.DivisionByZeroException {
        assertEquals(10, calculator.divide(10, 1),
                "Division ten by one should be ten");
        assertEquals(5, calculator.divide(5, 1),
                "Division five by one should be five");
    }

    //Dodawanie
    @Test
    @DisplayName("Addition of calculator")
    void testAdd() {
        assertEquals(7, calculator.add(2, 5),
                "Addition should work");
    }

    @RepeatedTest(10)
    @DisplayName("Ensure correct addition")
    void testAddition() {
        assertEquals(11, calculator.add(10, 1),
                "Adding ten to one should be eleven");
        assertEquals(6, calculator.add(5, 1),
                "Adding five to one should be six");
        assertEquals(15, calculator.add(0, 15),
                "Adding 0 to 15 should be 15");
        assertEquals(5, calculator.add(5, 0),
                "Adding 5 to 0 should be 5");
    }

    //Odejmowanie
    @Test
    @DisplayName("Subtraction of calculator")
    void testSubtract() {
        assertEquals(7, calculator.subtract(12, 5),
                "Subtraction should work");
    }

    @Test
    @DisplayName("Subtraction test")
    void testSubractionByZero(){
        assertEquals(5,calculator.subtract(5,0));
    }

    @RepeatedTest(10)
    @DisplayName("Ensure correct subtraction")
    void testSubtraction() {
        assertEquals(11, calculator.subtract(12, 1),
                "Subtracting 12 by 1 should be 11");
        assertEquals(6, calculator.subtract(7, 1),
                "Subtracting 7 by 1 should be 6");
        assertEquals(-15, calculator.subtract(0, 15),
                "Subtracting 0 by 15 should be -15");
        assertEquals(5, calculator.subtract(5, 0),
                "Subtracting 5 by 0 should be 5");
    }

    @TestFactory
    Stream<DynamicTest> testDifferentDivision() {
        Calculator calculator = new Calculator();
        double[][] data = new double[][]{{6,3,2}, {8,2,4}, {4,2,2}};
        return Arrays.stream(data).map(entry -> {
            double val1 = entry[0];
            double val2 = entry[1];
            double result = entry[2];
            return dynamicTest(val1+" / "+val2+" = "+ result,
                () -> {
                    assertEquals(result, calculator.divide(val1, val2));
                });
        });

    }

    @TestFactory
    Stream<DynamicTest> testDifferentDivisionByZero() {
        Calculator calculator = new Calculator();
        double[] data = new double[]{6, 8, 4};
        return Arrays.stream(data).mapToObj(entry -> {
            double val1 = entry;
            return dynamicTest(val1 + " / 0:",
                    () -> {
                        assertThrows(Calculator.DivisionByZeroException.class, () -> {
                            calculator.divide(val1, 0);
                        });
                    });
        });
    }

    @ParameterizedTest
    @CsvSource({"1,2,2",
            "2,3,6",
            "4,1,4",
            "5,5,25"})
    void testMultiplyWithCsvFileSource(int val1, int val2, int result) {
        Calculator calculator = new Calculator();
        assertEquals(result, calculator.multiply(val1, val2));
    }
}


