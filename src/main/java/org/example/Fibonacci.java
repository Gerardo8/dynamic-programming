package org.example;

import java.util.HashMap;
import java.util.Map;

public class Fibonacci {

    private final Map<Integer, Long> memo = new HashMap<>();

    public static void main(String[] args) {
        final int n = 60;
        System.out.println(Fibonacci.apply(n, HashMap.newHashMap(n)));
    }

    public static long apply(int n, Map<Integer, Long> memo) {

        if (memo.containsKey(n)) {
            return memo.get(n);
        } else if (n <= 2) {
            memo.put(n, 1L);
            return 1L;
        }

        final var result = apply(n - 1, memo) + apply(n - 2, memo);
        memo.put(n, result);
        return result;
    }
}