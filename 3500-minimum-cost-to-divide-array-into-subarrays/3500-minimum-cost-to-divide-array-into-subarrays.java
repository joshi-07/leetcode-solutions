class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];
        
        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }
        
        long[] dp = new long[n + 1];
        long totalCost = prefixCost[n];
        
        for (int l = n - 1; l >= 0; l--) {
            long min = Long.MAX_VALUE;
            long kTerm = (long) k * (totalCost - prefixCost[l]);
            for (int r = l; r < n; r++) {
                long subCost = prefixNums[r + 1] * (prefixCost[r + 1] - prefixCost[l]) + kTerm + dp[r + 1];
                if (subCost < min) {
                    min = subCost;
                }
            }
            dp[l] = min;
        }
        
        return dp[0];
    }
}