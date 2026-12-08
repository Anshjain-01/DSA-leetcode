
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] ps = new long[n];
        ps[0] = nums[0];
        for (int i = 1; i < n; i++) {
            ps[i] = nums[i] + ps[i - 1];
        }
        long md = Long.MAX_VALUE;
        int indx = 0;
        for (int i = 0; i < n; i++) {
            long leftSum = ps[i];
            long rightSum = ps[n - 1] - ps[i];
            long leftAvg = leftSum / (i + 1);
            long rightAvg = 0;
            if (i != n - 1) {
                rightAvg = rightSum / (n - i - 1);
            }
            long diff = Math.abs(leftAvg - rightAvg);
            if (diff < md) {
                md = diff;
                indx = i;
            }
        }
        return indx;
    }
}
