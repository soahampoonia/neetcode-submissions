class Solution {
    public boolean isSubsequence(String s, String t) {
        int left = 0;
        int right = 0;
        if (s.length() == 0) return true;

        while (right < t.length()) {
            if (t.charAt(right) == s.charAt(left)) {
                left++;
                if (left == s.length()) return true;
            }
            right++;
        }
        return false;
    }
}