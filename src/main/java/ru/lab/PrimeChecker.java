package ru.lab;

/** Задание 8.2. Проверка простоты перебором делителей. */
public class PrimeChecker {
    public boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        if (n == 2) {
            return true;
        }
        if (n % 2 == 0) {
            return false;
        }
        // Условие эквивалентно divisor * divisor <= n, но не переполняет int.
        for (int divisor = 3; divisor <= n / divisor; divisor += 2) {
            if (n % divisor == 0) {
                return false;
            }
        }
        return true;
    }
}
