class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] map = new boolean[128][128];
        for (char[] m : mappings) {
            map[m[0]][m[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {
            int j = 0;
            while (j < m) {
                char cSub = sub.charAt(j);
                char cS = s.charAt(i + j);
                if (cSub != cS && !map[cSub][cS]) {
                    break;
                }
                j++;
            }
            if (j == m) {
                return true;
            }
        }

        return false;
    }
}