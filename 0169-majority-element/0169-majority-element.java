class Solution {
    public int majorityElement(int[] nums) {
        int maxCount = nums[0];
        int count = 1;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == maxCount) {
                count++;
            } else {
                count--;
                if (count == 0) {
                    maxCount = nums[i];
                    count = 1;
                }
            }
        }

        return maxCount;
    }
}