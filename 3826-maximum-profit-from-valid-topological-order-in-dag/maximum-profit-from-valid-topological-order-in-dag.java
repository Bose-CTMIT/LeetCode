class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            pre[v] |= (1 << u);
        }

        int maxMask = 1 << n;
        int[] dp = new int[maxMask];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < maxMask; mask++) {
            if (dp[mask] == -1) {
                continue;
            }
            
            int pos = Integer.bitCount(mask) + 1;
            
            for (int i = 0; i < n; i++) {
                // Check if node i is not yet visited and all its prerequisites are met
                if ((mask & (1 << i)) == 0 && (mask & pre[i]) == pre[i]) {
                    int nextMask = mask | (1 << i);
                    dp[nextMask] = Math.max(dp[nextMask], dp[mask] + score[i] * pos);
                }
            }
        }
        return dp[maxMask - 1];
    }
}
