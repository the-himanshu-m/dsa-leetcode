class Solution {
    public int maxScore(int[] nums, int k) {
        int leftSum = 0;
        for (int i = 0; i < k; i++) {
            leftSum += nums[i];
        }

        int sum = leftSum, max = leftSum;
        int rightIndex = nums.length - 1;
        for (int i = k - 1; i >= 0; i--) {
            sum += nums[rightIndex--];
            sum -= nums[i];

            max = Math.max(max, sum);
        }

        return max;
    }
}