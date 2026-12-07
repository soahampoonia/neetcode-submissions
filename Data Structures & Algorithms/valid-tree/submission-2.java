class Solution {
    public boolean validTree(int n, int[][] edges) {
        List<List<Integer>> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            list.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            list.get(edge[0]).add(edge[1]);
            list.get(edge[1]).add(edge[0]);
        }

        Deque<Integer> que = new ArrayDeque<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);

        que.add(0);

        while (!que.isEmpty()) {
            int size = que.size();

            for (int i = 0; i < size; i++) {

                int cur = que.poll();

                List<Integer> listy = list.get(cur);

                for (int j = 0; j < listy.size(); j++) {

                    if (map.getOrDefault(cur, -1).equals(listy.get(j))) continue;

                    if (map.containsKey(listy.get(j))) {
                        return false;
                    }
                    map.put(listy.get(j), cur);
                    que.add(listy.get(j));
                }
            }
        }
        return (map.size() == n);
    }
}
