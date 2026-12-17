class Solution {
    public int maxArea(int[] heights) {
        int max = 0;
        int left = 0;
        int right = heights.length - 1;

        while (left <= right) {
            int rh = heights[right];
            int lh = heights[left];

            int small = Math.min(lh, rh);

            if (small * (right - left) > max) max = small * (right - left);

            if (lh < rh) {
                left++;
            } else {
                right--;
            }
        }
        return max;
    }
}
