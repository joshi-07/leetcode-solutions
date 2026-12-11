class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        if (n > m) return false;

        int[] prefix = new int[n + 1];
        prefix[0] = -1;
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j < m) {
                prefix[i + 1] = j;
                j++;
            } else {
                prefix[i + 1] = m;
            }
        }

        if (prefix[n] < m) return true;

        int[] suffix = new int[n + 1];
        suffix[n] = m;
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j >= 0) {
                suffix[i] = j;
                j--;
            } else {
                suffix[i] = -1;
            }
        }

        for (int i = 0; i < n; i++) {
            if (prefix[i] + 1 < suffix[i + 1]) {
                return true;
            }
        }

        return false;
    }
}