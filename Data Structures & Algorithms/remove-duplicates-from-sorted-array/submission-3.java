class Solution {
    public int removeDuplicates(int[] nums) {
        int unique = 0;
        int search = 1;

        Set<Integer> set = new HashSet<>();
        set.add(nums[0]);

        while (search < nums.length) {
            if (nums[search] == nums[unique]) {
                search++;
            } else {
                unique++;
                nums[unique] = nums[search];
                search++;
            }
        }
        return unique + 1;
    }
}