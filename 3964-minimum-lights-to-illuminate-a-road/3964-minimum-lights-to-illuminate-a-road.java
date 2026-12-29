
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diff = new int[n + 1];

        // Step 1: Mark existing bulb ranges
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Greedy placement
        int count = 0;
        int active = 0;
        int extraCoverUntil = -1;

        for (int i = 0; i < n; i++) {

            active += diff[i];

            // Already illuminated
            if (active > 0 || i <= extraCoverUntil) {
                continue;
            }

            // Install bulb as far right as possible
            int pos = Math.min(n - 1, i + 1);

            count++;

            extraCoverUntil = Math.min(n - 1, pos + 1);
        }

        return count;
    }
}
