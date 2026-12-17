class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] d = new int[n];
        for (int i = 1; i < n; i++) {
            d[i] = nums[i] - nums[i - 1];
        }
        // f[i]: length of longest arithmetic subarray ending at i
        // g[i]: length of longest arithmetic subarray starting at i
        int[] f = new int[n];
        int[] g = new int[n];
        Arrays.fill(f, 2);
        Arrays.fill(g, 2);
        f[0] = 1;
        g[n - 1] = 1;
        for (int i = 2; i < n; i++) {
            if (d[i] == d[i - 1]) {
                f[i] = f[i - 1] + 1;
            }
        }
        for (int i = n - 3; i >= 0; i--) {
            if (d[i + 1] == d[i + 2]) {
                g[i] = g[i + 1] + 1;
            }
        }
        int ans = 3; // Since n >= 4, changing 1 element always yields length >= 3
        for (int i = 0; i < n; i++) {
            // 1. No change needed
            ans = Math.max(ans, Math.max(f[i], g[i]));
            // 2. Change nums[i] to extend the left subarray
            if (i > 0) {
                ans = Math.max(ans, f[i - 1] + 1);
            }
            // 3. Change nums[i] to extend the right subarray
            if (i + 1 < n) {
                ans = Math.max(ans, g[i + 1] + 1);
            }
            // 4. Change nums[i] to bridge the left and right subarrays
            if (i > 0 && i < n - 1) {
                int gap = nums[i + 1] - nums[i - 1];
                if (gap % 2 == 0) {
                    int targetDiff = gap / 2;
                    int mergedLen = 3; // Includes nums[i-1], modified nums[i], and nums[i+1]

                    if (i > 1 && d[i - 1] == targetDiff) {
                        mergedLen += f[i - 1] - 1;
                    }
                    if (i < n - 2 && d[i + 2] == targetDiff) {
                        mergedLen += g[i + 1] - 1;
                    }
                    ans = Math.max(ans, mergedLen);
                }
            }
        }
        return ans;
    }
}
