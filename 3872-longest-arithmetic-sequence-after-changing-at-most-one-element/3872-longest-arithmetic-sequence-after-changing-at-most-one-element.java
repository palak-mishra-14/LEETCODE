
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Calculate longest arithmetic subarray ending at i
        left[0] = 1;

        for (int i = 1; i < n; i++) {
            if (i == 1 ||
                nums[i] - nums[i - 1] ==
                nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        // Calculate longest arithmetic subarray starting at i
        right[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {
            if (i == n - 2 ||
                nums[i + 1] - nums[i] ==
                nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        int ans = 2;

        // Without changing any element
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);
        }

        // Change first or last element
        ans = Math.max(ans, right[1] + 1);
        ans = Math.max(ans, left[n - 2] + 1);

        // Change one middle element
        for (int i = 1; i < n - 1; i++) {

            ans = Math.max(ans, left[i - 1] + 1);
            ans = Math.max(ans, right[i + 1] + 1);

            long diff = (long) nums[i + 1] - nums[i - 1];

            if (diff % 2 == 0) {
                long d = diff / 2;

                int l = 1;
                int r = 1;

                // Extend left side
                if (i >= 2 &&
                    (long) nums[i - 1] - nums[i - 2] == d) {
                    l = left[i - 1];
                }

                // Extend right side
                if (i + 2 < n &&
                    (long) nums[i + 2] - nums[i + 1] == d) {
                    r = right[i + 1];
                }

                ans = Math.max(ans, l + 1 + r);
            }
        }

        return ans;
    }
}
