class Solution {
    Set<Integer> set;
    public List<List<Integer>> permute(int[] nums) {
        this.set = new HashSet<>();
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> listy = new ArrayList<>();
        int i = 0;

        dfs(list, listy, nums);

        return list;
    }

    public void dfs(List<List<Integer>> list, List<Integer> listy, int[] nums) {
        if (listy.size() == nums.length) {
            list.add(new ArrayList<>(listy));
            return;
        }

        for (int j = 0; j < nums.length; j++) {
            if (set.contains(nums[j])) continue;
            set.add(nums[j]);
            listy.add(nums[j]);
            dfs(list, listy, nums);
            listy.remove(Integer.valueOf(nums[j]));
            set.remove(nums[j]);
        }
    }
}
