class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] pre = new int[n];

        // Store prerequisites of every node
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            pre[v] |= (1 << u);
        }

        int total = 1 << n;

        int[] dp = new int[total];

        java.util.Arrays.fill(dp, -1);

        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; v++) {

                // Already processed
                if ((mask & (1 << v)) != 0) {
                    continue;
                }

                // Check whether all prerequisites are processed
                if ((pre[v] & mask) == pre[v]) {

                    int newMask = mask | (1 << v);

                    int profit = dp[mask] + score[v] * position;

                    dp[newMask] = Math.max(dp[newMask], profit);
                }
            }
        }

        return dp[total - 1];
    }
}