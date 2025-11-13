package org.example.calculations;
public class Calculator {
    public int multiply(int a, int b) {
        return a * b;
    }
    public double divide(double a, double b) throws DivisionByZeroException {
        if (b == 0){
            throw new DivisionByZeroException("Can't divide by 0");
        }
        return a / b;
    }

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public class DivisionByZeroException extends Exception {
        public DivisionByZeroException(String errorMessage) {
            super(errorMessage);
        }
    }
}




