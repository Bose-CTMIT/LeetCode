class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        Boolean[][][] memo = new Boolean[n + 1][m + 1][2000];
        return dfs(0, 0, 0, s1, s2, memo);
    }

    private boolean dfs(int i, int j, int diff, String s1, String s2, Boolean[][][] memo) {
        int n = s1.length();
        int m = s2.length();

        if (i == n && j == m) {
            return diff == 0;
        }

        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }
        boolean res = false;

        if (i < n && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < n && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + num, s1, s2, memo)) {
                    res = true;
                    break;
                }
            }
        }
        else if (j < m && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < m && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - num, s1, s2, memo)) {
                    res = true;
                    break;
                }
            }
        }
        else {
            if (diff == 0) {
                if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
                    res = dfs(i + 1, j + 1, 0, s1, s2, memo);
                }
            } else if (diff > 0) {
                if (j < m) {
                    res = dfs(i, j + 1, diff - 1, s1, s2, memo);
                }
            } else {
                if (i < n) {
                    res = dfs(i + 1, j, diff + 1, s1, s2, memo);
                }
            }
        }
        return memo[i][j][diff + 1000] = res;
    }
}
