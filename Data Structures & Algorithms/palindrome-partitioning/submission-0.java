class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> list = new ArrayList<>();

        List<String> listy = new ArrayList<>();

        int x = 0;

        dfs(list, listy, x, s);

        return list;

    }

    public void dfs(List<List<String>> list, List<String> listy, int x, String s) {
        if (x == s.length()) { //not sure this is the right base case
            list.add(new ArrayList<>(listy));
            return;
        }

        for (int j = x + 1; j <= s.length(); j++) {
            if (isPalindrome(s.substring(x, j))) {
                listy.add(s.substring(x, j));
                
                dfs(list, listy, j, s);
                
                if (listy.size() > 0) {
                    listy.remove(listy.size() - 1);
                }
               
            }
            
        }
        //not sure if either of these are right
    }


    public Boolean isPalindrome(String word) {
        int left = 0;
        int right = word.length() - 1;

        while (left <= right) {
            if (word.charAt(left) != word.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }
}
