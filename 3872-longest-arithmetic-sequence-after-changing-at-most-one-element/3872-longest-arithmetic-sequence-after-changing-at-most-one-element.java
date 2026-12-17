class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n < 3) return n;

        int[] diff = new int[n];
        for (int i = 1; i < n; i++) {
            diff[i] = nums[i] - nums[i - 1];
        }

        int[] prefix = new int[n];
        prefix[0] = 1;
        prefix[1] = 2;
        for (int i = 2; i < n; i++) {
            prefix[i] = (diff[i] == diff[i - 1]) ? prefix[i - 1] + 1 : 2;
        }

        int[] suffix = new int[n];
        suffix[n - 1] = 1;
        suffix[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            suffix[i] = (diff[i + 1] == diff[i + 2]) ? suffix[i + 1] + 1 : 2;
        }

        int ans = 3;

        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, Math.max(prefix[i], suffix[i]));

            if (i > 0) {
                ans = Math.max(ans, prefix[i - 1] + 1);
            }
            if (i + 1 < n) {
                ans = Math.max(ans, suffix[i + 1] + 1);
            }
            if (i > 0 && i < n - 1) {
                int gap = nums[i + 1] - nums[i - 1];
                if (gap % 2 == 0) {
                    int step = gap / 2;
                    int len = 3;
                    if (i > 1 && step == diff[i - 1]) {
                        len += prefix[i - 1] - 1;
                    }
                    if (i < n - 2 && step == diff[i + 2]) {
                        len += suffix[i + 1] - 1;
                    }
                    ans = Math.max(ans, len);
                }
            }
        }

        return ans;
    }
}