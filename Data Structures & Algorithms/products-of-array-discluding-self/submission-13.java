class Solution {
    public int[] productExceptSelf(int[] nums) {
        int leftToRight = 1;

        int[] arr = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            arr[i] = leftToRight;
            leftToRight *= nums[i];
        }

        int rightToLeft = 1;

        for (int i = nums.length - 1; i >= 0; i--) {
            arr[i] *= rightToLeft;
            rightToLeft *= nums[i];
        }
        return arr;
    }
}  
