class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: Use difference array to mark illumination ranges of existing bulbs
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Prefix sum to get coverage count at each position, and count dark segments
        int ans = 0;
        int darkLen = 0;
        int covered = 0;

        for (int i = 0; i < n; i++) {
            covered += diff[i];
            if (covered == 0) {
                darkLen++;
            } else {
                ans += (darkLen + 2) / 3;
                darkLen = 0;
            }
        }
        // Handle trailing dark segment
        ans += (darkLen + 2) / 3;

        return ans;
    }
}