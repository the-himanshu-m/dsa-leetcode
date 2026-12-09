class Solution {
    public int longestOnes(int[] nums, int k) {
        int zero = 0;
        int left = 0, right = 0;

        int max = 0, length = 0;

        while (right < nums.length) {
            if (nums[right] == 0) zero++;
            while (zero > k) {
                if (nums[left] == 0) zero--;
                left++;
            }

            length = right - left + 1;
            max = Math.max(max, length);
            right++;
        }

        return max;
    }
}