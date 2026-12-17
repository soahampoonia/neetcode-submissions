class Solution {
    public int trap(int[] height) {
        int left = 0;
        int maxleft = 0;
        int right = height.length - 1;
        int maxright = 0;
        int volume = 0;

        while (left <= right) {
            int lh = height[left];
            int rh = height[right];

            if (lh > maxleft) maxleft = lh;
            if (rh > maxright) maxright = rh;

            if (maxleft < maxright) {
                volume += maxleft - lh;
                left++;
            } else {
                volume += maxright - rh;
                right--;
            }
        }
        return volume;

    }
}
