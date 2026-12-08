class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> list = new ArrayList<>();
        StringBuilder cur = new StringBuilder();
        int left = 0;
        int right = 0;

        dfs(list, n, cur, left, right);

        return list;

    }


    public void dfs(List<String> list, int n, StringBuilder cur, int left, int right) {
        if (cur.length() == n*2) {
            list.add(cur.toString());
            return;
        }
            if (left < n) {
                cur.append("(");
                dfs(list, n, cur, left + 1, right);
                cur.deleteCharAt(cur.length() - 1);
            }

            if (right < left) {
                cur.append(")");
                dfs(list, n, cur, left, right + 1);
                cur.deleteCharAt(cur.length() - 1);
            }        
    }
}
