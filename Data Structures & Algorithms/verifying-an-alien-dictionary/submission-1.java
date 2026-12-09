class Solution {
    public boolean isAlienSorted(String[] words, String order) {
        int index = 0;
        int len = Integer.MAX_VALUE;
        for (String word : words) {
            if (word.length() < len) len = word.length();
        }
        int prev = 0;
        int cur = 0;
        Boolean diff = false;
        for (int i = 1; i < words.length; i++) {
            len = Math.min(words[i-1].length(), words[i].length());
            diff = false;
            for (int j = 0; j < len; j++) {
                prev = order.indexOf(words[i-1].charAt(j));
                cur = order.indexOf(words[i].charAt(j));

                if (prev > cur) {
                    diff = true;
                    return false;
                }
                if (prev < cur) {
                    diff = true;
                    break;
                } 
            }
            if (diff == false && (words[i-1].length() > words[i].length())) return false;
        }
        return true;
    }
}