class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> list = new ArrayList<>();

        HashMap<Character, String> map = new HashMap<>();

        if (digits.length() == 0) return new ArrayList<>();

        map.put('2', "abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");
        int x = 0;
        StringBuilder str = new StringBuilder();

        dfs(map, list, x, digits, str);

        return list;

    }

    public void dfs(Map<Character, String> map, List<String> list, int x, String digits, StringBuilder str) {
        
        if (x == digits.length()) {
            list.add(str.toString());
            return;
        }

        String num = map.get(digits.charAt(x));

        for (int i = 0; i < num.length(); i++) {

            str.append(num.charAt(i));
            
            dfs(map, list, x+1, digits, str);
            str.deleteCharAt(str.length() - 1);
        }

    }
}
