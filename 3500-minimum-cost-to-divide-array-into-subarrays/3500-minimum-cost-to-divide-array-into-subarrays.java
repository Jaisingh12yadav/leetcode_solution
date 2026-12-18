
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        // Step 1: Build prefix sums
        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        // Step 2: DP array
        long[] dp = new long[n + 1];

        // Step 3: Calculate from right to left
        for (int i = n - 1; i >= 0; i--) {

            long extra = (long) k *
                         (prefixCost[n] - prefixCost[i]);

            long minCost = Long.MAX_VALUE;

            // Try every possible ending position
            for (int j = i + 1; j <= n; j++) {

                long current =
                    prefixNums[j] *
                    (prefixCost[j] - prefixCost[i])
                    + dp[j];

                minCost = Math.min(minCost, current);
            }

            dp[i] = extra + minCost;
        }

        return dp[0];
    }
}
