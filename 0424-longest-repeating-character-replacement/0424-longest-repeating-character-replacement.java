class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int[] hash = new int[26];

        int maxLength = 0, maxFreq = 0, left = 0, right = 0;

        while (right < n) {
            int index = s.charAt(right) - 'A';
            hash[index]++;
            maxFreq = Math.max(maxFreq, hash[index]);

            if ((right - left + 1) - maxFreq > k) {
                hash[s.charAt(left) - 'A']--;
                left++;
            }

            maxLength = Math.max(maxLength, right - left + 1);
            right++;
        }

        return maxLength;
    }
}