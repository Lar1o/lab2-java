package ru.lab;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    private final Calculator calculator = new Calculator();

    @ParameterizedTest
    @CsvSource({"2, 3, 5", "-2, 3, 1", "-2, -3, -5", "0, 0, 0", "0.1, 0.2, 0.3"})
    void adds(double a, double b, double expected) {
        assertEquals(expected, calculator.add(a, b), 1e-12);
    }

    @ParameterizedTest
    @CsvSource({"5, 3, 2", "3, 5, -2", "-2, -3, 1", "0, 0, 0", "0.3, 0.1, 0.2"})
    void subtracts(double a, double b, double expected) {
        assertEquals(expected, calculator.subtract(a, b), 1e-12);
    }

    @ParameterizedTest
    @CsvSource({"2, 3, 6", "-2, 3, -6", "-2, -3, 6", "0, 5, 0", "0.5, 0.5, 0.25"})
    void multiplies(double a, double b, double expected) {
        assertEquals(expected, calculator.multiply(a, b), 1e-12);
    }

    @ParameterizedTest
    @CsvSource({"6, 3, 2", "-6, 3, -2", "-6, -3, 2", "0, 5, 0", "1, 4, 0.25", "5, 2, 2.5"})
    void divides(double a, double b, double expected) {
        assertEquals(expected, calculator.divide(a, b), 1e-12);
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.0, -0.0})
    void rejectsDivisionByZero(double divisor) {
        assertThrows(ArithmeticException.class, () -> calculator.divide(1, divisor));
    }
}
