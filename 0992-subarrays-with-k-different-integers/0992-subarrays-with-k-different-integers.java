class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return helper(nums, k) - helper(nums, k - 1);
    }

    private int helper(int[] nums, int k) {
        if (k < 0) return 0;

        int count = 0, left = 0;
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int right = 0; right < nums.length; right++) {
            int curr = nums[right];
            map.put(curr, map.getOrDefault(curr, 0) + 1);

            while (map.size() > k) {
                int remove = nums[left];

                map.put(remove, map.getOrDefault(remove, 1) - 1);
                if (map.get(remove) == 0) {
                    map.remove(remove);
                }

                left++;
            }

            count += right - left + 1;
        }

        return count;
    }
}