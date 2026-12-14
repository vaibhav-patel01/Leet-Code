import java.util.*;

class Solution {
    public int countPyramids(int[][] grid) {
        int result = count(grid);               
        Collections.reverse(Arrays.asList(grid));
        result += count(grid);                   
        return result;
    }

    private int count(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        int[][] dp = new int[rows][cols];
        int result = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 0) continue;

                dp[i][j] = 1;
                if (i > 0 && j > 0 && j < cols - 1 && grid[i - 1][j] == 1) {
                    dp[i][j] = Math.min(dp[i - 1][j - 1], dp[i - 1][j + 1]) + 1;
                    result += dp[i][j] - 1;
                }
            }
        }
        return result;
    }
}