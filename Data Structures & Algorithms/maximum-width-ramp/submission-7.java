class Solution {
    public int maxWidthRamp(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        int max = 0;

        while (left < right) {
            if (nums[left] > nums[right]) {
                if (nums[left + 1] > nums[left] || nums[right - 1] > nums[left]) {
                    right--;
                } else left++;
            } else {
                if (right - left > max) max = right - left;
                right--;
            }
        }
        return max;
    }
}
