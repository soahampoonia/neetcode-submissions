class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> listy = new ArrayList<>();

        int i = 0;

        dfs(list, listy, i, nums, target);

        return list;

    }


    public void dfs(List<List<Integer>> list, List<Integer> listy, int i, int[] nums, int target) {
        int sum = 0;
        for (int x = 0; x < listy.size(); x++) {
            sum += listy.get(x);
        }
        if (sum == target) {
            list.add(new ArrayList<>(listy));
            return;
        }
        if (sum > target) return;

        for (int j = i; j < nums.length; j++) {
            listy.add(nums[j]);
            dfs(list, listy, j, nums, target);
            listy.remove(listy.size() - 1);
        }
    }
}
