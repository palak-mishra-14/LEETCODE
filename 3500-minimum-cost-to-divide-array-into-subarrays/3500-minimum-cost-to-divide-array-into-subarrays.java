
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] sum = new long[n + 1];
        long[] pref = new long[n + 1];

        for (int i = 0; i < n; i++) {
            sum[i + 1] = sum[i] + nums[i];
            pref[i + 1] = pref[i] + cost[i];
        }

        long total = pref[n];

        long[] dp = new long[n + 1];

        dp[0] = 0;

        for (int j = 1; j <= n; j++) {

            dp[j] = Long.MAX_VALUE;

            for (int i = 0; i < j; i++) {

                long curr = dp[i]
                    + (sum[j] + (long) k) * (pref[j] - pref[i]);

                // Penalty only when starting a new subarray
                if (i > 0) {
                    curr += (long) k * (total - pref[i]);
                }

                dp[j] = Math.min(dp[j], curr);
            }
        }

        return dp[n];
    }
}
