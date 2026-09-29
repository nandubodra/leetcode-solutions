class Solution {
    public boolean isMonotonic(int[] nums) {
          int a = 0;
          for(int i=0;i<nums.length-1;i++) {
            int diff = nums[i+1] - nums[i];
            if(diff != 0) {
                if( ( a > 0 && diff < 0) || (a < 0 && diff > 0)) {
                    return false;
                    
                }
                a = diff;
            }
          }
          return true;
    }
}