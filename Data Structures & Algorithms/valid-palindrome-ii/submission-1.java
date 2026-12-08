class Solution {
    public boolean validPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        StringBuilder lefthalf = new StringBuilder();
        StringBuilder righthalf = new StringBuilder();

        Boolean skip = false;

        while (left <= right) {
            if (s.charAt(left) != s.charAt(right)) {
                if (isPalindrome(left + 1, right, s) || isPalindrome(left, right - 1, s)) return true;
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public boolean isPalindrome(int left, int right, String s) {

        while (left <= right) {
            if (s.charAt(left) != s.charAt(right)) return false;

            left++;
            right--;
        }
        return true;
    }
}