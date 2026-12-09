class Solution {
    public int totalFruit(int[] nums) {
        int max = 0, length = 0;
        HashMap<Integer, Integer> map = new HashMap<>();

        int left = 0, right = 0;
        while (right < nums.length) {
            int num = nums[right];
            map.put(num, map.getOrDefault(num, 0) + 1);

            while (map.size() > 2) {
                int remove = nums[left];
                map.put(remove, map.get(remove) - 1);

                if (map.get(remove) == 0) {
                    map.remove(remove);
                }

                left++;
            }

            
            length = right - left + 1;
            max = Math.max(max, length);
            right++;
        }

        return max;
    }
}