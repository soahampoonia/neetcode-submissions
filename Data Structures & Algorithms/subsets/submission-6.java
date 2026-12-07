class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        
        List<Integer> listy = new ArrayList<>();

        int i = 0;

        dfs(list, listy, nums, i);

        return list;

    }


    public void dfs(List<List<Integer>> list, List<Integer> listy, int[] nums, int i) {
        list.add(new ArrayList<>(listy));

        for (int j = i; j < nums.length; j++) {
            listy.add(nums[j]);
            dfs(list, listy, nums, j+1);
            listy.remove(listy.size() - 1);
        }
    }
}
