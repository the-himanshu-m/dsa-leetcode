class Solution {
    public int minGroups(int[][] intervals) {
        int[] start = new int[intervals.length];
        int[] end = new int[intervals.length];

        for (int i = 0; i < intervals.length; i++) {
            start[i] = intervals[i][0];
            end[i] = intervals[i][1];
        }

        Arrays.sort(start);
        Arrays.sort(end);

        int i = 0, j = 0, count = 0, max = 0;
        while (i < start.length && j < end.length) {
            if (start[i] <= end[j]) {
                count++;
                i++;
            } else {
                count--;
                j++;
            }

            max = Math.max(max, count);
        }

        return max;
    }
}