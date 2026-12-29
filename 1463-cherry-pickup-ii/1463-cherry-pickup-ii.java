
class Solution {

    int solve(int i, int j1, int j2, int[][] grid, int[][][] dp) {

        int rows = grid.length;
        int cols = grid[0].length;

        if (i == rows - 1) {
            if (j1 == j2) {
                return grid[i][j1];
            }
            return grid[i][j1] + grid[i][j2];
        }

        if (dp[i][j1][j2] != -1) {
            return dp[i][j1][j2];
        }

        int maxi = Integer.MIN_VALUE;

        for (int move1 = -1; move1 <= 1; move1++) {

            for (int move2 = -1; move2 <= 1; move2++) {

                int newJ1 = j1 + move1;
                int newJ2 = j2 + move2;

                if (newJ1 >= 0 && newJ1 < cols &&
                    newJ2 >= 0 && newJ2 < cols) {

                    int value;

                    if (j1 == j2) {
                        value = grid[i][j1];
                    } else {
                        value = grid[i][j1] + grid[i][j2];
                    }

                    value += solve(i + 1, newJ1, newJ2, grid, dp);

                    maxi = Math.max(maxi, value);
                }
            }
        }

        return dp[i][j1][j2] = maxi;
    }

    public int cherryPickup(int[][] grid) {

        int rows = grid.length;
        int cols = grid[0].length;

        int[][][] dp = new int[rows][cols][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                for (int k = 0; k < cols; k++) {
                    dp[i][j][k] = -1;
                }
            }
        }

        return solve(0, 0, cols - 1, grid, dp);
    }
}
