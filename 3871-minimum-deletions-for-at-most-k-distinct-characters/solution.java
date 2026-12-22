class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int distinct = 0;
        int ans = 0;

        for (char c : s.toCharArray()) {
            if (freq[c - 'a'] == 0) {
                distinct++;
            }
            freq[c - 'a']++;
        }

        Arrays.sort(freq);

        for (int f : freq) {
            if (distinct <= k) {
                break;
            }

            if (f > 0) {
                ans += f;
                distinct--;
            }
        }

        return ans;
    }
}