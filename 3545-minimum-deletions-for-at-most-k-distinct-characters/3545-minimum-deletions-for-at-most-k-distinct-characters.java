class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        // Count frequency
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Store non-zero frequencies
        int[] count = new int[26];
        int index = 0;

        for (int f : freq) {
            if (f > 0) {
                count[index++] = f;
            }
        }

        // Already at most k distinct characters
        if (index <= k) {
            return 0;
        }

        // Sort frequencies
        Arrays.sort(count, 0, index);

        // Remove smallest frequencies
        int deletions = 0;

        for (int i = 0; i < index - k; i++) {
            deletions += count[i];
        }

        return deletions;
    }
}