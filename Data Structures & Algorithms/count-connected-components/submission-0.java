class Solution {
    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> list = new ArrayList<>();

        int count = 0;

        for (int i = 0; i < n; i++) {
            list.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            list.get(edge[0]).add(edge[1]);
            list.get(edge[1]).add(edge[0]);
        }

        Deque<Integer> que = new ArrayDeque<>();
        Set<Integer> set = new HashSet<>();

        for (int i = 0; i < n; i++) {

            if (set.contains(i)) {
                continue;
            }
            count++;
            
            que.add(i);
            set.add(i);

            while (!que.isEmpty()) {

                int cur = que.poll();

                set.add(cur);

                int size = list.get(cur).size();

                for (int j = 0; j < size; j++) {

                    List<Integer> listy = list.get(cur);

                    if (set.contains(listy.get(j))) continue;
                    
                    set.add(listy.get(j));
                    
                    que.add(listy.get(j));
                }
                    
            }
        
        }      
        return count;
    }
}

