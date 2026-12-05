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
            
            int curr = que.poll();

                List<Integer> listy = list.get(curr);

                for (int j = 0; j < listy.size(); j++) {

                    if (listy.get(j).equals(map.get(curr))) continue;
                    
                    if (map.containsKey(listy.get(j))) {
                        return false;
                    }
                    map.put(listy.get(j), curr); 
                    que.add(listy.get(j));
                }  
            
        }
        return (map.size() == n);
    }
}
