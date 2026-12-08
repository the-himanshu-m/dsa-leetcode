class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int left = 0, right = 0;
        int max = 0, count = 0;

        int[] hash = new int[256];
        Arrays.fill(hash, -1);

        while (right < n) {
            int ch = s.charAt(right);
            int curr = hash[ch];
            if (curr != -1 && curr >= left) {
                left = curr + 1;
            }

            count = right - left + 1;
            max = Math.max(max, count);
            hash[ch] = right;
            right++;
        }

        return max;
    }
}