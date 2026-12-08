
class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;
        long f = 0, l = 0;

        for(int num : nums) {
            l += num;
        }

        int res = 0;
        long ans = Long.MAX_VALUE;

        for(int i = 0; i < n; i++) {

            f += nums[i];
            l -= nums[i];

            long left = f / (i + 1);

            long right = 0;

            if(i != n - 1) {
                right = l / (n - i - 1);
            }

            long avg = Math.abs(left - right);

            if(avg < ans) {
                ans = avg;
                res = i;
            }
        }

        return res;
    }
}
