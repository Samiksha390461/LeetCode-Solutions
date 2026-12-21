class Solution {
    Boolean[][][] dp;
    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        dp = new Boolean[n + 1][m + 1][2001];

        return dfs(s1, s2, 0, 0, 1000);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 1000;
        }

        if (dp[i][j][diff] != null) {
            return dp[i][j][diff];
        }

        int num = 0;

        for (int p = i; p < s1.length() && Character.isDigit(s1.charAt(p)); p++) {
            num = num * 10 + (s1.charAt(p) - '0');

            if (dfs(s1, s2, p + 1, j, diff + num)) {
                return dp[i][j][diff] = true;
            }
        }

        num = 0;

        for (int p = j; p < s2.length() && Character.isDigit(s2.charAt(p)); p++) {
            num = num * 10 + (s2.charAt(p) - '0');

            if (dfs(s1, s2, i, p + 1, diff - num)) {
                return dp[i][j][diff] = true;
            }
        }

        if (diff > 1000 && j < s2.length() && Character.isLetter(s2.charAt(j))) {
            if (dfs(s1, s2, i, j + 1, diff - 1)) {
                return dp[i][j][diff] = true;
            }
        }

        if (diff < 1000 && i < s1.length() && Character.isLetter(s1.charAt(i))) {
            if (dfs(s1, s2, i + 1, j, diff + 1)) {
                return dp[i][j][diff] = true;
            }
        }

        if (diff == 1000 && i < s1.length() && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && s1.charAt(i) == s2.charAt(j)) {

            if (dfs(s1, s2, i + 1, j + 1, diff)) {
                return dp[i][j][diff] = true;
            }
        }

        return dp[i][j][diff] = false;
        
    }
}