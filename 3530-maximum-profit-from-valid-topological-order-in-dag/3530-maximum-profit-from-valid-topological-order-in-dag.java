
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] pre = new int[n];

        // Store prerequisites of every node
        for (int[] e : edges) {
            pre[e[1]] |= (1 << e[0]);
        }

        int total = 1 << n;

        int[] dp = new int[total];

        // -1 means unreachable state
        java.util.Arrays.fill(dp, -1);

        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                // Skip already processed nodes
                if ((mask & (1 << i)) != 0) {
                    continue;
                }

                // Check whether all prerequisites are completed
                if ((pre[i] & mask) == pre[i]) {

                    int newMask = mask | (1 << i);

                    int profit = dp[mask] + score[i] * pos;

                    dp[newMask] = Math.max(
                        dp[newMask],
                        profit
                    );
                }
            }
        }

        return dp[total - 1];
    }
}
