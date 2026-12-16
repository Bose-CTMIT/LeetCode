class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int best = 1;
        int prevSize = 0;
        int start = 0;

        while (start < n) {
            int end = start;
            while (end + 1 < n && nums[end] <= nums[end + 1]) {
                end++;
            }

            int currSize = end - start + 1;
            best = Math.max(best, Math.min(n, currSize + 1));

            if (start > 0) {
                boolean canBridge = prevSize == 1 
                                 || currSize == 1 
                                 || nums[start - 2] <= nums[start] 
                                 || nums[start - 1] <= nums[start + 1];
                if (canBridge) {
                    best = Math.max(best, prevSize + currSize);
                }
            }

            prevSize = currSize;
            start = end + 1;
        }

        return best;
    }
}
