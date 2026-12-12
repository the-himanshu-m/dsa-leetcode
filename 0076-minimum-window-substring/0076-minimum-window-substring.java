class Solution {
    public String minWindow(String s, String t) {
        int n = s.length(), m = t.length();
        int count = 0, min = Integer.MAX_VALUE, start = -1, left = 0;
        int[] hash = new int[256];

        for (int i = 0; i < m; i++) {
            hash[t.charAt(i)]++;
        }

        for (int right = 0; right < n; right++) {
            char rChar = s.charAt(right);
            if (hash[rChar] > 0) count++;
            hash[rChar]--;

            while (count == m) {
                if ((right - left + 1) < min) {
                    min = right - left + 1;
                    start = left;
                }

                char lChar = s.charAt(left);
                hash[lChar]++;
                if (hash[lChar] > 0) count--;
                left++;
            }
        }

        return (start == -1) ? "" : s.substring(start, start + min);
    }
}