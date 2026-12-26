package ru.lab;

import java.util.Arrays;
import java.util.Map;

/** Пример работы сортировки с выводом исходного и отсортированного массивов. */
public class Demo {
    @SuppressWarnings("unchecked")
    public static void main(String[] args) {
        Map<String, Object>[] products = (Map<String, Object>[]) new Map<?, ?>[] {
            Map.of("name", "Блокнот", "price", 300),
            Map.of("name", "Альбом", "price", 150),
            Map.of("name", "Ручка", "price", 50)
        };

        System.out.println("Исходный массив: " + Arrays.toString(products));
        System.out.println("По цене: "
                + Arrays.toString(PracticalFunctions.getSortedArray(products, "price")));
        System.out.println("По названию: "
                + Arrays.toString(PracticalFunctions.getSortedArray(products, "name")));
    }
}
