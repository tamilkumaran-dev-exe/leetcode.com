class Solution {
    private String s1, s2;
    private Boolean[][][] dp;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        dp = new Boolean[s1.length() + 1][s2.length() + 1][2001];
        return solve(0, 0, 0);
    }

    private boolean solve(int i, int j, int diff) {
        if (i == s1.length() && j == s2.length())
            return diff == 0;

        if (dp[i][j][diff + 1000] != null)
            return dp[i][j][diff + 1000];

        boolean ans = false;

        if (diff <= 0) {
            int num = 0;

            for (int k = i; k < s1.length() && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + s1.charAt(k) - '0';

                if (solve(k + 1, j, diff + num)) {
                    ans = true;
                    break;
                }
            }
        }

        if (!ans && diff >= 0) {
            int num = 0;

            for (int k = j; k < s2.length() && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + s2.charAt(k) - '0';

                if (solve(i, k + 1, diff - num)) {
                    ans = true;
                    break;
                }
            }
        }

        if (!ans) {
            if (diff > 0 && j < s2.length() && Character.isLetter(s2.charAt(j))) {
                ans = solve(i, j + 1, diff - 1);
            } else if (diff < 0 && i < s1.length() && Character.isLetter(s1.charAt(i))) {
                ans = solve(i + 1, j, diff + 1);
            } else if (diff == 0 && i < s1.length() && j < s2.length()
                    && Character.isLetter(s1.charAt(i)) && s1.charAt(i) == s2.charAt(j)) {
                ans = solve(i + 1, j + 1, 0);
            }
        }

        return dp[i][j][diff + 1000] = ans;
    }
}