class Solution
{
    public int maxProfit(int n, int[][] edges, int[] score)
    {
        int[] prereq = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            prereq[v] |= (1 << u);
        }
        int fullMask = 1 << n;
        int[] dp = new int[fullMask];
        Arrays.fill(dp, -1);
        dp[0] = 0;
        for (int mask = 0; mask < fullMask; mask++) {
            if (dp[mask] == -1) continue;
            int pos = Integer.bitCount(mask)+1;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) continue;
                if ((mask & prereq[i]) == prereq[i]) {
                    int nextMask = mask | (1 << i);
                    int candidate = dp[mask] + score[i] * pos;
                    if (candidate > dp[nextMask]) {
                        dp[nextMask] = candidate;
                    }
                }
            }
        }
        return dp[fullMask-1];
    }
}
