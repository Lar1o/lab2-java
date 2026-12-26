package ru.lab;

import java.math.BigInteger;
import java.util.Map;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;
import static ru.lab.PracticalFunctions.*;

class PracticalFunctionsTest {
    @ParameterizedTest(name = "pow({0}, {1}) = {2}")
    @CsvSource({
        "2, 1, 2", "2, 5, 32", "0, 3, 0", "1, 100, 1",
        "-2, 3, -8", "-2, 4, 16", "-1, 5, -1", "0.5, 3, 0.125", "1.5, 2, 2.25"
    })
    void raisesToNaturalPower(double x, int n, double expected) {
        assertEquals(expected, pow(x, n), 1e-12);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, Integer.MIN_VALUE})
    void rejectsNonNaturalExponent(int n) {
        assertThrows(IllegalArgumentException.class, () -> pow(2, n));
    }

    @ParameterizedTest
    @MethodSource("nonFiniteNumbers")
    void rejectsNonFiniteBase(double x) {
        assertThrows(IllegalArgumentException.class, () -> pow(x, 1));
    }

    static Stream<Double> nonFiniteNumbers() {
        return Stream.of(Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY);
    }

    @ParameterizedTest(name = "gcd({0}, {1}) = {2}")
    @CsvSource({
        "48, 18, 6", "18, 48, 6", "7, 13, 1", "12, 12, 12", "36, 9, 9",
        "0, 8, 8", "8, 0, 8", "0, 0, 0", "1, 123456, 1",
        "9223372036854775807, 0, 9223372036854775807",
        "9223372036854775807, 9223372036854775806, 1"
    })
    void findsGreatestCommonDivisor(long a, long b, long expected) {
        assertEquals(expected, gcd(a, b));
    }

    @ParameterizedTest
    @CsvSource({"-1, 2", "2, -1", "-1, -1"})
    void rejectsNegativeGcdArguments(long a, long b) {
        assertThrows(IllegalArgumentException.class, () -> gcd(a, b));
    }

    @ParameterizedTest(name = "minDigit({0}) = {1}")
    @CsvSource({
        "0, 0", "7, 7", "9, 9", "111, 1", "987, 7", "123, 1",
        "5317, 1", "1005, 0", "90876, 0", "9223372036854775807, 0"
    })
    void findsMinimumDigit(long x, int expected) {
        assertEquals(expected, minDigit(x));
    }

    @ParameterizedTest
    @ValueSource(longs = {-1, Long.MIN_VALUE})
    void rejectsNegativeDigitInput(long x) {
        assertThrows(IllegalArgumentException.class, () -> minDigit(x));
    }

    @ParameterizedTest(name = "fibb({0})")
    @CsvSource({
        "0, 0", "1, 1", "2, 1", "3, 2", "5, 5", "10, 55", "20, 6765",
        "50, 12586269025", "93, 12200160415121876738", "100, 354224848179261915075",
        "1000, 43466557686937456435688527675040625802564660517371780402481729089536555417949051890403879840079255169295922593080322634775209689623239873322471161642996440906533187938298969649928516003704476137795166849228875"
    })
    void findsExactFibonacciNumber(int n, String expected) {
        assertEquals(new BigInteger(expected), fibb(n));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 1001, Integer.MAX_VALUE})
    void rejectsOutOfRangeFibonacciIndex(int n) {
        assertThrows(IllegalArgumentException.class, () -> fibb(n));
    }

    @ParameterizedTest(name = "pluralizeRecords({0})")
    @CsvSource(delimiter = '|', value = {
        "0 | В результате выполнения запроса было найдено 0 записей",
        "1 | В результате выполнения запроса была найдена 1 запись",
        "2 | В результате выполнения запроса были найдены 2 записи",
        "3 | В результате выполнения запроса были найдены 3 записи",
        "4 | В результате выполнения запроса были найдены 4 записи",
        "5 | В результате выполнения запроса было найдено 5 записей",
        "10 | В результате выполнения запроса было найдено 10 записей",
        "11 | В результате выполнения запроса было найдено 11 записей",
        "12 | В результате выполнения запроса было найдено 12 записей",
        "13 | В результате выполнения запроса было найдено 13 записей",
        "14 | В результате выполнения запроса было найдено 14 записей",
        "20 | В результате выполнения запроса было найдено 20 записей",
        "21 | В результате выполнения запроса была найдена 21 запись",
        "22 | В результате выполнения запроса были найдены 22 записи",
        "23 | В результате выполнения запроса были найдены 23 записи",
        "24 | В результате выполнения запроса были найдены 24 записи",
        "25 | В результате выполнения запроса было найдено 25 записей",
        "100 | В результате выполнения запроса было найдено 100 записей",
        "101 | В результате выполнения запроса была найдена 101 запись",
        "111 | В результате выполнения запроса было найдено 111 записей",
        "112 | В результате выполнения запроса было найдено 112 записей",
        "114 | В результате выполнения запроса было найдено 114 записей",
        "121 | В результате выполнения запроса была найдена 121 запись",
        "122 | В результате выполнения запроса были найдены 122 записи",
        "1000 | В результате выполнения запроса было найдено 1000 записей",
        "9223372036854775807 | В результате выполнения запроса было найдено 9223372036854775807 записей"
    })
    void agreesAllWordsInSentence(long n, String expected) {
        assertEquals(expected, pluralizeRecords(n));
    }

    @ParameterizedTest
    @ValueSource(longs = {-1, Long.MIN_VALUE})
    void rejectsNegativeRecordCount(long n) {
        assertThrows(IllegalArgumentException.class, () -> pluralizeRecords(n));
    }

    @ParameterizedTest(name = "sort: {0}")
    @MethodSource("sortingCases")
    void sortsObjects(String description, Map<String, Object>[] input, String key,
                     Map<String, Object>[] expected) {
        Map<String, Object>[] before = input.clone();
        Map<String, Object>[] actual = getSortedArray(input, key);
        assertArrayEquals(expected, actual);
        assertArrayEquals(before, input, "Порядок исходного массива не должен меняться");
        assertNotSame(input, actual);
    }

    static Stream<Arguments> sortingCases() {
        Map<String, Object> a = Map.of("name", "Альбом", "price", 150);
        Map<String, Object> b = Map.of("name", "Блокнот", "price", 300);
        Map<String, Object> c = Map.of("name", "Ручка", "price", 50);
        Map<String, Object> samePrice = Map.of("name", "Карандаш", "price", 150);
        Map<String, Object> negative = Map.of("value", -5);
        Map<String, Object> zero = Map.of("value", 0);
        Map<String, Object> decimal = Map.of("value", 1.5);
        Map<String, Object> large = Map.of("value", Long.MAX_VALUE);
        Map<String, Object> smaller = Map.of("value", Long.MAX_VALUE - 1);
        return Stream.of(
            Arguments.of("пустой массив", array(), "price", array()),
            Arguments.of("один объект", array(a), "price", array(a)),
            Arguments.of("числовой ключ", array(b, c, a), "price", array(c, a, b)),
            Arguments.of("строковый ключ", array(c, b, a), "name", array(a, b, c)),
            Arguments.of("готовый порядок", array(c, a, b), "price", array(c, a, b)),
            Arguments.of("обратный порядок", array(b, a, c), "price", array(c, a, b)),
            Arguments.of("одинаковые ключи", array(a, samePrice, c), "price", array(c, a, samePrice)),
            Arguments.of("отрицательное, ноль, дробь", array(decimal, zero, negative), "value",
                    array(negative, zero, decimal)),
            Arguments.of("точность больших long", array(large, smaller), "value", array(smaller, large))
        );
    }

    @SafeVarargs
    private static Map<String, Object>[] array(Map<String, Object>... objects) {
        return objects;
    }

    @ParameterizedTest(name = "cesar({0}, {1}, {2})")
    @CsvSource(delimiter = '|', emptyValue = "", value = {
        "привет | 0 | encode | привет",
        "привет | 33 | encode | привет",
        "привет | 66 | decode | привет",
        "я | 1 | encode | а",
        "а | 1 | decode | я",
        "е | 1 | encode | ё",
        "ё | 1 | encode | ж",
        "ё | 1 | decode | е",
        "АаЁёЯя | 1 | encode | БбЖжАа",
        "а | -1 | encode | я",
        "а | -1 | decode | б",
        "а | 34 | encode | б",
        "а | 2147483647 | encode | б",
        "а | -2147483648 | encode | ю",
        "а | -2147483648 | decode | в",
        "'ABC 123!? 🙂 і' | 8 | encode | 'ABC 123!? 🙂 і'",
        "'' | 8 | encode | ''",
        "'' | 8 | decode | ''",
        "хакуна матата | 8 | encode | эзтыхз фзъзъз",
        "эзтыхз фзъзъз | 8 | decode | хакуна матата"
    })
    void encodesAndDecodesRussianText(String input, int shift, String action, String expected) {
        assertEquals(expected, cesar(input, shift, action));
    }

    @ParameterizedTest
    @CsvSource({"encode, 1", "encode, -35", "decode, 8", "decode, 100"})
    void preservesSpacesAndForeignCharacters(String action, int shift) {
        assertEquals(" 123, ABC! 🙂 ", cesar(" 123, ABC! 🙂 ", shift, action));
    }

    @ParameterizedTest
    @CsvSource({"encode, 0", "encode, 1", "encode, 32", "encode, -35"})
    void decryptsEncryptedFullAlphabet(String action, int shift) {
        String alphabet = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ";
        assertEquals(alphabet, cesar(cesar(alphabet, shift, action), shift, "decode"));
    }

    @ParameterizedTest
    @MethodSource("invalidActions")
    void rejectsInvalidCipherAction(String action) {
        assertThrows(IllegalArgumentException.class, () -> cesar("текст", 1, action));
    }

    static Stream<String> invalidActions() {
        return Stream.of("", "encrypt", "ENCODE", null);
    }

    @ParameterizedTest
    @ValueSource(strings = {"encode", "decode"})
    void rejectsNullText(String action) {
        assertThrows(IllegalArgumentException.class, () -> cesar(null, 1, action));
    }
}
