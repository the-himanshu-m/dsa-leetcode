class Solution {
    public boolean lemonadeChange(int[] bills) {
        if (bills[0] > 5) return false;

        int five = 0, ten = 0;

        for (int num : bills) {
            if (num == 5) {
                five++;
            } else if (num == 10) {
                if (five > 0) {
                    ten++;
                    five--;
                } else {
                    return false;
                }
            } else {
                if (ten > 0 && five > 0) {
                    ten--;
                    five--;
                } else if (five >= 3) {
                    five -= 3;
                } else {
                    return false;
                }
            }
        }

        return true;
    }
}