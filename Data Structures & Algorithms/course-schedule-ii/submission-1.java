class Solution {
    int index;
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> list = new ArrayList<>();

        for (int i = 0; i < numCourses; i++) {
            list.add(new ArrayList<>());
        }

        for (int[] prereq : prerequisites) {
            list.get(prereq[0]).add(prereq[1]);
        }

        int[] order = new int[numCourses];
        this.index = 0;

        int[] state = new int[numCourses];

        for (int i = 0; i < numCourses; i++) {
            if (state[i] == 0) {
                if (dfs(list, i, state, order) == false) return new int[]{};
            }
        }
        return order;
    }

    public Boolean dfs(List<List<Integer>> list, int i, int[] state, int[] order) {
        if (state[i] == 1) return false;

        if (state[i] == 2) return true;

        state[i] = 1;

        List<Integer> listy = list.get(i);
            
            for (int j = 0; j < listy.size(); j++) {
                if (dfs(list, listy.get(j), state, order) == false) return false;
            }
        
        state[i] = 2;
        order[index] = i;
        index++;
        return true;
    }
}
