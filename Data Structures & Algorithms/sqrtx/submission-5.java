class Solution {
    public int mySqrt(int x) {
        if (x == 1 || x == 0) return x;
        
        int low = 2;
        int high = x;

        while (low <= high) {
            int mid = (high - low) / 2 + low;
            int val = x/mid;
            if (val == mid) return mid;

            if(mid < val) {
                low = mid + 1;
            } else high = mid - 1;
        }
        return high;
    }
}