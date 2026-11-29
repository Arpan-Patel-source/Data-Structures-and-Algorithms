class Solution
{
    int[] p;
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests)
    {
        p = new int[n];
        for (int i = 0; i < n; i++) p[i] = i;

        boolean[] ans = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            int u = find(requests[i][0]), v = find(requests[i][1]);
            boolean ok = true;
            if (u != v) {
                for (int[] r : restrictions) {
                    int x = find(r[0]), y = find(r[1]);
                    if ((u == x && v == y) || (u == y && v == x)) {
                        ok = false;
                        break;
                    }
                }
                if (ok) p[u] = v;
            }
            ans[i] = ok;
        }
        return ans;
    }
    int find(int x) {
        return p[x] == x ? x : (p[x] = find(p[x]));
    }
}
