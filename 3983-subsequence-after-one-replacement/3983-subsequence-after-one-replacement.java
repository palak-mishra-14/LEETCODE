class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int i = 0;
        int j = 0;

        if (s.length() > t.length()) {
            return false;
        }

        for (int k = 0; k < t.length(); k++) {

            int prev = i;

            if (i < s.length() && s.charAt(i) == t.charAt(k)) {
                i++;
            }

            if (j < s.length() && s.charAt(j) == t.charAt(k)) {
                j++;
            }

            j = Math.max(j, prev + 1);

            if (i == s.length() || j == s.length()) {
                return true;
            }
        }

        return false;
    }
}