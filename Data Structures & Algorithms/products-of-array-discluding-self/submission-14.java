class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] prefix = new int[nums.length];

        int leftmult = 1;

        for (int i = 0; i < nums.length; i++) {
            prefix[i] = leftmult;
            leftmult *= nums[i];
        }

        int rightmult = 1;

        for (int i = nums.length - 1; i >= 0; i--) {
            prefix[i] *= rightmult;
            rightmult *= nums[i];
        }
        return prefix;
    }
}  
