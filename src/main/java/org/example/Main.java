package org.example;

import java.util.Arrays;
import java.util.HashMap;

public class Main {

    public static void main(String[] args) {

        final int n = 7;
        // Fibonacci
        System.out.println("Fibonacci");

        System.out.println("Max: " + Fibonacci.apply(n, HashMap.newHashMap(n)));

        // SumUntil
        System.out.println("Sum Until");

        System.out.println("Max: " + SumUntil.sum(n));

        // ClimbingStairs
        System.out.println("Climbing Stairs");

        System.out.println("Max: " + ClimbingStairs.apply(n));
        System.out.println("Max: " + ClimbingStairs.applyWithOptimization(n));

        System.out.println("Max: " + ClimbingStairs.applyWithSteps(n, 5));

        System.out.println("Max: " + ClimbingStairs.applyWithStepsOptimization(n, 5));
        final boolean[] rs = {false, true, false, true, true, false, false};
        System.out.println("Max: " + ClimbingStairs.applyWithStepsAndReadStairs(n, 3, rs));

        // Paid Stairs
        System.out.println("Paid Stairs");

        System.out.println("Min cost: " + ClimbingStairs.paidStairs(3, new int[]{0, 3, 2, 4}));

        // Unique Paths combinatorial
        System.out.println("Unique Paths combinatorial");
        System.out.println("Max: " + UniquePaths.maxCombinations(3, 5));

        // Unique Paths combinatorial with constraints
        System.out.println("Unique Paths combinatorial");
        System.out.println("Max: " + UniquePaths.maxCombinations(3, 5));

        // Unique Paths combinatorial
        System.out.println("Unique Paths combinatorial");
        final var matrix = new int[][]{
                {0, 0, 0, 1, 0},
                {1, 0, 0, 0, 1},
                {0, 0, 1, 0, 0},
                {0, 1, 1, 0, 0},
                {0, 0, 0, 0, 0},
        };
        System.out.println("Max: " + UniquePaths.maxCombinationsWithConstraints(matrix));

        // Unique Paths max cost
        System.out.println("Unique Paths max cost");
        final var matrixWithCosts = new int[][]{
                {0, 5, 3, 1, 0},
                {1, 6, 3, 4, 1},
                {8, 5, 3, 5, 2},
                {5, 9, 8, 1, 8},
                {7, 2, 3, 6, 0},
        };
        System.out.println("Path: " + UniquePaths.maxCost(matrixWithCosts));
        // Unique Paths max cost
        System.out.println("Unique Paths max cost path");
        System.out.println("Path: " + Arrays.deepToString(UniquePaths.maxCostPath(matrixWithCosts)));

    }
}
