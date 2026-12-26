package ru.lab;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Map;

/** Решения заданий 1–7. Готовые алгоритмы степени, НОД и сортировки не используются. */
public final class PracticalFunctions {
    private static final String LOWER = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя";
    private static final String UPPER = "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ";

    private PracticalFunctions() {
    }

    /** Задание 1. Натуральный показатель n >= 1; результат имеет тип double. */
    public static double pow(double x, int n) {
        if (n < 1 || !Double.isFinite(x)) {
            throw new IllegalArgumentException("Нужны конечное основание и натуральный показатель");
        }
        double result = 1;
        for (int i = 0; i < n; i++) {
            result *= x;
        }
        return result;
    }

    /** Задание 2. Алгоритм Евклида для неотрицательных целых; gcd(0, 0) = 0. */
    public static long gcd(long a, long b) {
        if (a < 0 || b < 0) {
            throw new IllegalArgumentException("Аргументы должны быть неотрицательными");
        }
        while (b != 0) {
            long remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }

    /** Задание 3. Цифры выделяются арифметически, без min и преобразования в строку. */
    public static int minDigit(long x) {
        if (x < 0) {
            throw new IllegalArgumentException("Число должно быть неотрицательным");
        }
        if (x == 0) {
            return 0;
        }
        int minimum = 9;
        while (x > 0) {
            int digit = (int) (x % 10);
            if (digit < minimum) {
                minimum = digit;
            }
            x /= 10;
        }
        return minimum;
    }

    /** Задание 4. F(0) = 0, F(1) = 1; BigInteger сохраняет точность при n = 1000. */
    public static BigInteger fibb(int n) {
        if (n < 0 || n > 1000) {
            throw new IllegalArgumentException("n должно находиться в диапазоне от 0 до 1000");
        }
        BigInteger previous = BigInteger.ZERO;
        BigInteger current = BigInteger.ONE;
        for (int i = 0; i < n; i++) {
            BigInteger next = previous.add(current);
            previous = current;
            current = next;
        }
        return previous;
    }

    /** Задание 5. Согласуются существительное и слова «была/были/было найдена/найдены/найдено». */
    public static String pluralizeRecords(long n) {
        if (n < 0) {
            throw new IllegalArgumentException("Количество должно быть неотрицательным");
        }
        long lastTwo = n % 100;
        long last = n % 10;
        if (lastTwo >= 11 && lastTwo <= 14) {
            return "В результате выполнения запроса было найдено " + n + " записей";
        }
        if (last == 1) {
            return "В результате выполнения запроса была найдена " + n + " запись";
        }
        if (last >= 2 && last <= 4) {
            return "В результате выполнения запроса были найдены " + n + " записи";
        }
        return "В результате выполнения запроса было найдено " + n + " записей";
    }

    /**
     * Задание 6. Объект представлен Map; ключи одного вызова — числа либо строки.
     * Сортировка вставками возвращает новый массив, не меняя порядок исходного.
     */
    @SuppressWarnings("unchecked")
    public static Map<String, Object>[] getSortedArray(Map<String, Object>[] array, String key) {
        Map<String, Object>[] result = (Map<String, Object>[]) new Map<?, ?>[array.length];
        for (int i = 0; i < array.length; i++) {
            result[i] = array[i];
        }
        for (int i = 1; i < result.length; i++) {
            Map<String, Object> item = result[i];
            int j = i - 1;
            while (j >= 0 && compare(result[j].get(key), item.get(key)) > 0) {
                result[j + 1] = result[j];
                j--;
            }
            result[j + 1] = item;
        }
        return result;
    }

    private static int compare(Object left, Object right) {
        if (left instanceof Number && right instanceof Number) {
            // Сравнение десятичных значений без потери разницы между большими long.
            return new BigDecimal(left.toString()).compareTo(new BigDecimal(right.toString()));
        }
        if (left instanceof String a && right instanceof String b) {
            return a.compareTo(b);
        }
        throw new IllegalArgumentException("Значения ключа должны быть числами либо строками");
    }

    /** Задание 7. Русский алфавит из 33 букв; остальные символы не изменяются. */
    public static String cesar(String str, int shift, String action) {
        if (str == null || !("encode".equals(action) || "decode".equals(action))) {
            throw new IllegalArgumentException("Нужны строка и действие encode или decode");
        }
        int offset = shift % 33;
        if ("decode".equals(action)) {
            offset = -offset;
        }
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char symbol = str.charAt(i);
            String alphabet = LOWER;
            int index = findLetter(alphabet, symbol);
            if (index == -1) {
                alphabet = UPPER;
                index = findLetter(alphabet, symbol);
            }
            if (index == -1) {
                result.append(symbol);
            } else {
                result.append(alphabet.charAt((index + offset + 33) % 33));
            }
        }
        return result.toString();
    }

    private static int findLetter(String alphabet, char symbol) {
        for (int i = 0; i < alphabet.length(); i++) {
            if (alphabet.charAt(i) == symbol) {
                return i;
            }
        }
        return -1;
    }

    // Ответ к заданию 7: cesar("эзтыхз фзъзъз", 8, "decode") = "хакуна матата".
}
