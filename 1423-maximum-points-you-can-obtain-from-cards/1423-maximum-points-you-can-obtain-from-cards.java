class Solution {
    public int maxScore(int[] nums, int k) {
        int leftSum = 0;
        for (int i = 0; i < k; i++) {
            leftSum += nums[i];
        }

        int maxSum = leftSum, rightIndex = nums.length - 1;
        int rightSum = 0;

        for (int i = k - 1; i >= 0; i--) {
            leftSum -= nums[i];
            rightSum += nums[rightIndex];
            rightIndex--;

            maxSum = Math.max(maxSum, leftSum + rightSum);
        }

        return maxSum;
    }
}