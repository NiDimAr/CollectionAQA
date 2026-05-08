package org.example.CountOfElements;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static <T> Map<T, Integer> countElements(T[] array) {

        Map<T, Integer> map = new HashMap<>();

        for (T item : array) {
            map.put(item, map.getOrDefault(item, 0) + 1);
        }

        return map;
    }

    public static void main(String[] args) {
        String[] arr = {"a", "b", "a", "c", "b", "a"};

        System.out.println(countElements(arr));
    }
}
