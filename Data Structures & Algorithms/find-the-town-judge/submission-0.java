class Solution {
    public int findJudge(int n, int[][] trust) {
        List<List<Integer>> list = new ArrayList<>();
        int[] arr = new int[n+1];

        for (int i = 0; i < n+1; i++) {
            list.add(new ArrayList<>());
        }

        for (int i = 0; i < trust.length; i++) {
            list.get(trust[i][1]).add(trust[i][0]);
            arr[trust[i][0]]++;
        }

        for (int i = 1; i < list.size(); i++) {
            List<Integer> listy = list.get(i);

            if ((listy.size() == n - 1) && (arr[i] <= 0)) return i;

        }
        return -1;
    }
}