package org.example;

public class SumUntil {

    public static long sum(int n) {
        final var memo = new Long[n + 1];
        memo[0] = 0L;

        for (int i = 1; i <= n; i++) {
            memo[i] = memo[i - 1] + i;
        }
        return memo[n];
    }
}
