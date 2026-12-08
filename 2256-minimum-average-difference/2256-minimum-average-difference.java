class Solution {
    public int minimumAverageDifference(int[] nums) {
        long Ts = 0;
        for(int num : nums) {
            Ts += num;
        }
        long Ls = 0;
        long minDiff = Integer.MAX_VALUE;
        int ans = 0;
        for(int i=0; i<nums.length; i++) {
            Ls += nums[i];
           long Rs = Ts - Ls;
           long leftAvg = Ls / (i + 1);
           long rightAvg = (i == nums.length - 1)
                           ? 0
                           : Rs / (nums.length - i - 1);

            long diff = Math.abs(leftAvg - rightAvg);
              if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }
      return ans;
    }
}