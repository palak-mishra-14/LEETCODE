
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        // Graph to store character replacements
        boolean[][] canReplace = new boolean[128][128];

        for (char[] mapping : mappings) {
            canReplace[mapping[0]][mapping[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        // Try every possible starting position
        for (int i = 0; i <= n - m; i++) {

            boolean match = true;

            for (int j = 0; j < m; j++) {

                char a = sub.charAt(j);
                char b = s.charAt(i + j);

                // Same character: no replacement needed
                if (a == b) {
                    continue;
                }

                // Check whether replacement is possible
                if (!canReplace[a][b]) {
                    match = false;
                    break;
                }
            }

            if (match) {
                return true;
            }
        }

        return false;
    }
}
