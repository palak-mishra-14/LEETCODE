
class Solution {

    public int countPyramids(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int ans = count(grid);

        // Reverse the grid vertically
        for (int i = 0; i < m / 2; i++) {
            int[] temp = grid[i];
            grid[i] = grid[m - 1 - i];
            grid[m - 1 - i] = temp;
        }

        // Count inverse pyramids
        ans += count(grid);

        return ans;
    }

    private int count(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];

        int count = 0;

        for (int i = m - 1; i >= 0; i--) {

            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1) {

                    dp[i][j] = 1;

                    if (i + 1 < m &&
                        j - 1 >= 0 &&
                        j + 1 < n) {

                        dp[i][j] += Math.min(
                            dp[i + 1][j - 1],
                            Math.min(
                                dp[i + 1][j],
                                dp[i + 1][j + 1]
                            )
                        );
                    }

                    count += dp[i][j] - 1;
                }
            }
        }

        return count;
    }
}
