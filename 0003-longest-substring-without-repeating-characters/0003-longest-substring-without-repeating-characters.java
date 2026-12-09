class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();

        int[] hash = new int[256] ;
        Arrays.fill(hash, -1);

        int left = 0, right = 0, length = 0, maxLength = 0;
        while (right < n) {
            char ch = s.charAt(right);
            if (hash[ch] >= left) {
                left = hash[ch] + 1;
            }

            hash[ch] = right;
            length = right - left + 1;
            maxLength = Math.max(maxLength, length);
            right++;
        }

        return maxLength;
    }
}