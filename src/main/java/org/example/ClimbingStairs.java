package org.example;

import java.util.Arrays;

public class ClimbingStairs {

    public static long apply(final int n) {

        final var memo = new long[n + 1];
        memo[0] = 1;
        memo[1] = 1;

        for (int i = 2; i <= n; i++) {
            memo[i] = memo[i - 1] + memo[i - 2];
        }

        return memo[n];
    }

    public static long applyWithOptimization(final int n) {

        long step0 = 1;
        long step1 = 1;
        long result = 0;

        for (int i = 2; i <= n; i++) {
            result = step0 + step1;
            step0 = step1;
            step1 = result;
        }

        return result;
    }

    public static long applyWithSteps(final int n, final int steps) {

        final var memo = new long[n + 1];
        memo[0] = 1;
        memo[1] = 1;


        for (int i = 2; i <= n; i++) {

            for (int j = 1; j <= steps; j++) {
                if (i - j < 0) {
                    continue;
                }
                memo[i] += memo[i - j];
            }
        }

        System.out.println(Arrays.toString(memo));

        return memo[n];
    }

    public static long applyWithStepsOptimization(final int n, final int steps) {

        final var memo = new long[steps];
        memo[0] = 1;

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j < steps; j++) {
                if (i - j < 0) {
                    continue;
                }
                memo[i % steps] += memo[(i - j) % steps];
            }
        }

        System.out.println(Arrays.toString(memo));

        return memo[n % steps];
    }

    public static long applyWithStepsAndReadStairs(final int n, final int steps, final boolean[] rs) {

        final var memo = new long[steps];
        memo[0] = 1;

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j < steps; j++) {
                if (i - j < 0) {
                    continue;
                }

                if (rs[i - 1]) {
                    memo[i % steps] = 0;
                } else {
                    memo[i % steps] += memo[(i - j) % steps];
                }
            }
        }

        System.out.println(Arrays.toString(memo));

        return memo[n % steps];
    }

    public static int paidStairs(final int n, final int[] cost) {
        final var memo = new int[n + 1];
        memo[0] = 0;
        memo[1] = cost[1];

        for (int i = 2; i <= n; i++) {
            memo[i] = min(memo[i - 1], memo[i - 2]) + cost[i];
        }

        return memo[n];
    }

    private static int min(final int first, final int second) {
        return first < second ? first : second;

    }
}
