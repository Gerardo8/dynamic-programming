package org.example;

import java.util.ArrayList;
import java.util.List;

public class UniquePaths {

    public static int maxCombinations(final int x, final int y) {
        final var memo = new int[x][y];

        memo[0][0] = 1;

        for (int i = 0; i < x; i++) {
            for (int j = 0; j < y; j++) {
                if (i > 0 && j > 0) {
                    memo[i][j] = memo[i - 1][j] + memo[i][j - 1];
                } else if (i > 0) {
                    memo[i][j] = memo[i - 1][j];
                } else if (j > 0) {
                    memo[i][j] = memo[i][j - 1];
                }
            }
        }

        return memo[x - 1][y - 1];
    }

    public static int maxCombinationsWithConstraints(final int[][] matrix) {

        final var x = matrix.length;
        final var y = matrix[0].length;

        final var memo = new int[x][y];

        memo[0][0] = 1;

        for (int i = 0; i < x; i++) {
            for (int j = 0; j < y; j++) {

                if (matrix[i][j] == 1) {
                    memo[i][j] = 0;
                    continue;
                }

                if (i > 0 && j > 0) {
                    memo[i][j] = memo[i - 1][j] + memo[i][j - 1];
                } else if (i > 0) {
                    memo[i][j] = memo[i - 1][j];
                } else if (j > 0) {
                    memo[i][j] = memo[i][j - 1];
                }
            }
        }

        return memo[x - 1][y - 1];
    }

    public static int maxCost(final int[][] matrix) {
        final var x = matrix.length;
        final var y = matrix[0].length;

        final var memo = new int[x][y];

        memo[0][0] = 1;

        for (int i = 0; i < x; i++) {
            for (int j = 0; j < y; j++) {

                if (i > 0 && j > 0) {
                    memo[i][j] = Math.max(memo[i - 1][j], memo[i][j - 1]) + matrix[i][j];
                } else if (i > 0) {
                    memo[i][j] = memo[i - 1][j] + matrix[i][j];
                } else if (j > 0) {
                    memo[i][j] = memo[i][j - 1] + matrix[i][j];
                }
            }
        }

        return memo[x - 1][y - 1];
    }

    public static int[][] maxCostPath(final int[][] matrix) {
        final var x = matrix.length;
        final var y = matrix[0].length;

        final var memo = new int[x][y];

        memo[0][0] = 1;

        for (int i = 0; i < x; i++) {
            for (int j = 0; j < y; j++) {

                if (i > 0 && j > 0) {
                    memo[i][j] = Math.max(memo[i - 1][j], memo[i][j - 1]) + matrix[i][j];
                } else if (i > 0) {
                    memo[i][j] = memo[i - 1][j] + matrix[i][j];
                } else if (j > 0) {
                    memo[i][j] = memo[i][j - 1] + matrix[i][j];
                }
            }
        }

        return getPath(memo, x - 1, y - 1, new ArrayList<int[]>()).toArray(new int[0][]);
    }

    private static List<int[]> getPath(int[][] dp, int i, int j, List<int[]> path) {
        if (i == 0 && j == 0) {
            path.add(new int[]{i, j});
            return path;
        } else if (i == 0) {
            path = getPath(dp, i, j - 1, path);
        } else if (j == 0) {
            path = getPath(dp, i - 1, j, path);
        } else {
            if (dp[i - 1][j] > dp[i][j - 1]) {
                path = getPath(dp, i - 1, j, path);
            } else {
                path = getPath(dp, i, j - 1, path);
            }
        }
        path.add(new int[]{i, j});
        return path;
    }
}
