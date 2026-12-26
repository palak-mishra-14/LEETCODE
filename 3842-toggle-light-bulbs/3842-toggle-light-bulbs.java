class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] status = new boolean[101];
        List<Integer> ans = new ArrayList<>();

        for (int bulb : bulbs) {
            status[bulb] = !status[bulb];
        }

        for (int i = 1; i <= 100; i++) {
            if (status[i]) {
                ans.add(i);
            }
        }

        return ans;
    }
}