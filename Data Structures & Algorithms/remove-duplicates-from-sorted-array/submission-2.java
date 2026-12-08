class Solution {
    public int removeDuplicates(int[] nums) {
        int unique = 0;
        int search = 1;

        Set<Integer> set = new HashSet<>();
        set.add(nums[0]);

        while (search < nums.length) {
            if (set.contains(nums[search])) {
                search++;
            } else {
                unique++;
                nums[unique] = nums[search];
                set.add(nums[unique]);
                search++;
            }
        }
        return unique + 1;
    }
}