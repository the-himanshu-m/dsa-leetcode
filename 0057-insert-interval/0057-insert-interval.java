class Solution {
    public int[][] insert(int[][] nums, int[] insert) {
        int i = 0, n = nums.length;
        List<int[]> ans = new ArrayList<>();

        while (i < n && insert[0] > nums[i][1]) {
            ans.add(nums[i]);
            i++;
        }

        int start = insert[0], end = insert[1];
        while (i < n && nums[i][0] <= end) {
            start = Math.min(nums[i][0], start);
            end = Math.max(nums[i][1], end);
            i++;
        }
        ans.add(new int[]{start, end});

        while (i < n) {
            ans.add(nums[i]);
            i++;
        }

        return ans.toArray(new int[ans.size()][]);
    }
}