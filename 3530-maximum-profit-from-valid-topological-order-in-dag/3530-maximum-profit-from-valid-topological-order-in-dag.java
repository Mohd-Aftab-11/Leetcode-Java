class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];
        for (int[] e : edges) {
            prereq[e[1]] |= (1 << e[0]);
        }
        
        int full = (1 << n) - 1;
        int[] dp = new int[1 << n];
        java.util.Arrays.fill(dp, -1);
        dp[0] = 0;
        
        int[] popcount = new int[1 << n];
        for (int m = 1; m <= full; m++) {
            popcount[m] = popcount[m >> 1] + (m & 1);
        }
        
        for (int mask = 0; mask <= full; mask++) {
            if (dp[mask] < 0) continue;
            
            int pos = popcount[mask] + 1;
            
            for (int v = 0; v < n; v++) {
                if ((mask & (1 << v)) != 0) continue;
                if ((prereq[v] & mask) != prereq[v]) continue;
                
                int nextMask = mask | (1 << v);
                int profit = dp[mask] + score[v] * pos;
                if (profit > dp[nextMask]) {
                    dp[nextMask] = profit;
                }
            }
        }
        return dp[full];
    }
}