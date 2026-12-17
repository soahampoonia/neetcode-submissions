class Solution {
    public int characterReplacement(String s, int k) {
        int[] arr = new int[26];

        int left = 0;
        int right = 0;
        int window = 0;
        int max = 0;

        while (right < s.length()) {
            
            
            arr[s.charAt(right) - 'A']++;
            if (arr[s.charAt(right) - 'A'] > max) max = arr[s.charAt(right) - 'A'];
            right++;

            while (right - left - max > k) {
                arr[s.charAt(left) - 'A']--;
                left++;
            }
            window = Math.max(window, right - left);
        }
        return window;
    }
}
