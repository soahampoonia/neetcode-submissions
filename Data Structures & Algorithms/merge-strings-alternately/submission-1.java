class Solution {
    public String mergeAlternately(String word1, String word2) {
        int left = 0;
        int right = 0;
        int flip = 0;
        StringBuilder merge = new StringBuilder();
        while (left < word1.length() && right < word2.length()) {
            if (flip % 2 == 0) {
                merge.append(word1.charAt(left));
                left++;
            } else {
                merge.append(word2.charAt(right));
                right++;
            }
            flip++;
        }
        while (left < word1.length()) {
            merge.append(word1.charAt(left));
            left++;
        }
        while (right < word2.length()) {
            merge.append(word2.charAt(right));
            right++;
        }
        return merge.toString();
    }
}