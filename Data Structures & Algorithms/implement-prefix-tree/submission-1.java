class PrefixTree {
    PrefixTree[] children;
    boolean isEnd;

    public PrefixTree() {
        this.children = new PrefixTree[26];
        this.isEnd = false;
    }

    public void insert(String word) {
        PrefixTree cur = this;

        for (int i = 0; i < word.length(); i++) {
            char x = word.charAt(i);
            int index = x - 'a';

            if (cur.children[index] == null) {
                cur.children[index] = new PrefixTree();
            }
            cur = cur.children[index];
        }
        cur.isEnd = true;
    }

    public boolean search(String word) {
        PrefixTree cur = this;
        for (int i = 0; i < word.length(); i++) {
            char x = word.charAt(i);
            int index = x - 'a';

            if (cur.children[index] == null) return false;

            cur = cur.children[index];
        }
        return cur.isEnd;
    }

    public boolean startsWith(String prefix) {
        PrefixTree cur = this;
        int len = prefix.length();
        for (int i = 0; i < prefix.length(); i++) {
            char x = prefix.charAt(i);
            int index = x - 'a';

            if (cur.children[index] == null) return false;

            cur = cur.children[index];
            if (i == len) {
                return true;
            }
        }
        return true;
    }
}