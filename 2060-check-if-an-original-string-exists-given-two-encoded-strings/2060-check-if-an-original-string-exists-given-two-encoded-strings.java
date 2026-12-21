class Solution {
    private boolean[][][] visited;

    public boolean possiblyEquals(String s1, String s2) {
        int n1 = s1.length(), n2 = s2.length();
        visited = new boolean[n1 + 1][n2 + 1][2000];
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff) {
        int n1 = s1.length(), n2 = s2.length();
        if (i == n1 && j == n2) return diff == 0;

        if (visited[i][j][diff + 1000]) return false;
        visited[i][j][diff + 1000] = true;

        if (diff == 0 && i < n1 && j < n2 && !Character.isDigit(s1.charAt(i)) && s1.charAt(i) == s2.charAt(j)) {
            if (dfs(s1, s2, i + 1, j + 1, 0)) return true;
        }

        if (diff > 0 && j < n2 && !Character.isDigit(s2.charAt(j))) {
            if (dfs(s1, s2, i, j + 1, diff - 1)) return true;
        }

        if (diff < 0 && i < n1 && !Character.isDigit(s1.charAt(i))) {
            if (dfs(s1, s2, i + 1, j, diff + 1)) return true;
        }

        if (diff <= 0 && i < n1 && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < n1 && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + num)) return true;
            }
        }

        if (diff >= 0 && j < n2 && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < n2 && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - num)) return true;
            }
        }

        return false;
    }
}