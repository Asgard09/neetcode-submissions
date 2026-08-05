class Solution {
    int count = 0;

    public int countSubstrings(String s) {
        for (int i = 0; i<s.length(); i++) {
            // Odd length
            count = expand(s, i, i);
            // Even length
            count = expand(s, i, i+1);
        }

        return count;
    }

    public int expand (String s, int l, int r) {
        while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
            count++;
            l--;
            r++;
        }

        return count;
    }
}