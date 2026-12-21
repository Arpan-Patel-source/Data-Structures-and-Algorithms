class Solution {
    Boolean[][][] memo;
    String s1, s2;
    int n, m;
    public boolean possiblyEquals(String s1, String s2)
    {
        this.s1 = s1;
        this.s2 = s2;
        n = s1.length();
        m = s2.length();
        memo = new Boolean[n + 1][m + 1][2001];
        return dfs(0, 0, 0);
    }

    boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) return diff == 0;
        if (memo[i][j][diff + 1000] != null) return memo[i][j][diff + 1000];

        if (i < n && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < Math.min(n, i + 3) && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + s1.charAt(k) - '0';
                if (dfs(k + 1, j, diff + val)) return memo[i][j][diff + 1000] = true;
            }
            return memo[i][j][diff + 1000] = false;
        }

        if (j < m && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < Math.min(m, j + 3) && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + s2.charAt(k) - '0';
                if (dfs(i, k + 1, diff - val)) return memo[i][j][diff + 1000] = true;
            }
            return memo[i][j][diff + 1000] = false;
        }

        boolean res = false;
        if (diff > 0 && j < m) res = dfs(i, j + 1, diff - 1);
        else if (diff < 0 && i < n) res = dfs(i + 1, j, diff + 1);
        else if (diff == 0 && i < n && j < m && s1.charAt(i) == s2.charAt(j)) res = dfs(i + 1, j + 1, 0);

        return memo[i][j][diff + 1000] = res;
    }
}
