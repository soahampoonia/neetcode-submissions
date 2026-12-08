class Solution {
    Boolean pos;
    int cok;
    public boolean exist(char[][] board, String word) {
        this.cok = board[0].length;
        this.pos = false;

        Set<Integer> set = new HashSet<>();

        int index = 0;

        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                dfs(board, word, set, index, r, c);
            }
        }

        return pos; 

    }


    public void dfs(char[][] board, String word, Set<Integer> set, int index, int r, int c) {
        if (r >= board.length || c >= board[0].length || r < 0 || c < 0 || index >= word.length() || index < 0) return;

        if (index == word.length() -1 && (word.charAt(index) == board[r][c] && !set.contains(r*cok + c))) {
            pos = true;
            return;
        }

        if (word.charAt(index) == board[r][c] && !set.contains(r*cok + c)) {
            index++;
            set.add(r * cok + c);
        } else return;

        dfs(board, word, set, index, r + 1, c);

        dfs(board, word, set, index, r - 1, c);

        dfs(board, word, set, index, r, c + 1);

        dfs(board, word, set, index, r, c - 1);

        index--;
        set.remove(r*cok + c);
        
    }
}
