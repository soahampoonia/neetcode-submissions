class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int[] prefix = new int[nums.length];
        int count = 0;

        int runningSum = 0;
        HashMap<Integer, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < prefix.length; i++) {
            if (nums[i] % 2 == 1) runningSum++;
            prefix[i] = runningSum;
        }

        for (int i = 0; i < prefix.length; i++) {
            if (!map.containsKey(prefix[i])) {
                map.put(prefix[i], new ArrayList<>());
            }
            map.get(prefix[i]).add(i);
        }

        for (int i = 0; i < prefix.length; i++) {
            if (prefix[i] == k) {
                count++;
            }
            int req = prefix[i] - k;
            if (map.containsKey(req)) count += map.get(req).size();
            
        }
        return count;
    }
}
