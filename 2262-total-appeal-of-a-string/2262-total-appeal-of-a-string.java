class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        Arrays.fill(last, -1);
        
        long total = 0;
        long cur = 0;
        
        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            cur += i - last[c];
            last[c] = i;
            total += cur;
        }
        
        return total;
    }
}