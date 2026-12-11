class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int exact = 0;
        int changed = 0;

        for (int i = 0; i < m; i++) {
            char ch = t.charAt(i);

            if (changed < n && s.charAt(changed) == ch) {
                changed++;
            }

 
            if (exact < n) {
                changed = Math.max(changed, exact + 1);
            }

            if (exact < n && s.charAt(exact) == ch) {
                exact++;
            }

            if (changed == n) return true;
        }

        return false;
    }
}