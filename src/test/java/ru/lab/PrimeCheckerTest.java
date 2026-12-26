package ru.lab;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PrimeCheckerTest {
    private final PrimeChecker checker = new PrimeChecker();

    @ParameterizedTest(name = "isPrime({0}) = {1}")
    @CsvSource({
        "-2147483648, false", "-7, false", "0, false", "1, false", "2, true",
        "3, true", "4, false", "9, false", "25, false", "49, false",
        "97, true", "121, false", "997, true", "1000, false",
        "2147395600, false", "2147483647, true"
    })
    void checksPrimality(int n, boolean expected) {
        assertEquals(expected, checker.isPrime(n));
    }
}
