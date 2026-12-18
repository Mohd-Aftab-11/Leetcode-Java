class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] P = new long[n + 1];
        long[] C = new long[n + 1];
        for (int i = 0; i < n; i++) {
            P[i + 1] = P[i] + nums[i];
            C[i + 1] = C[i] + cost[i];
        }
        
        final long INF = Long.MAX_VALUE / 4;
        long[] prev = new long[n + 1];
        Arrays.fill(prev, INF);
        prev[0] = 0;
        long answer = INF;
        
        int[] hull = new int[n + 1];
        
        for (int i = 1; i <= n; i++) {
            long[] cur = new long[n + 1];
            Arrays.fill(cur, INF);
            int head = 0, tail = 0;
            
            for (int j = 1; j <= n; j++) {
                int l = j - 1;
                
                // Add line for l: slope = -C[l], intercept = prev[l]
                if (prev[l] < INF) {
                    while (tail - head >= 2) {
                        int l1 = hull[tail - 2];
                        int l2 = hull[tail - 1];
                        // Remove l2 if intersection(l1,l2) >= intersection(l2,l)
                        if ((prev[l2] - prev[l1]) * (C[l] - C[l2])
                                >= (prev[l] - prev[l2]) * (C[l2] - C[l1])) {
                            tail--;
                        } else {
                            break;
                        }
                    }
                    hull[tail++] = l;
                }
                
                if (tail - head < 1) continue;
                
                long X = P[j] + (long) k * i;
                
                // Query: pop front while next line is better
                while (tail - head >= 2) {
                    int l1 = hull[head];
                    int l2 = hull[head + 1];
                    if (prev[l2] - prev[l1] <= (C[l2] - C[l1]) * X) {
                        head++;
                    } else {
                        break;
                    }
                }
                
                int best = hull[head];
                cur[j] = prev[best] + X * (C[j] - C[best]);
            }
            
            answer = Math.min(answer, cur[n]);
            prev = cur;
        }
        
        return answer;
    }
}