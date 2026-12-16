class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        Arrays.fill(left, 1);
        Arrays.fill(right, 1);

        int max = 1;

        // Non-decreasing subarray ending at i
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
            max = Math.max(max, left[i]);
        }

        // Non-decreasing subarray starting at i
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        // Replace element at index i
        for (int i = 0; i < n; i++) {

            int l = i > 0 ? left[i - 1] : 0;
            int r = i < n - 1 ? right[i + 1] : 0;

            max = Math.max(max, Math.max(l, r) + 1);

            if (i > 0 && i < n - 1
                    && nums[i - 1] <= nums[i + 1]) {

                max = Math.max(max, l + r + 1);
            }
        }

        return max;
    }
}