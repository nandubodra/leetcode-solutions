class Solution {
    public int[] singleNumber(int[] nums) {
        int index = 0;
        Arrays.sort(nums);
        int[] ans = new int[2];
        for(int i=0; i<nums.length; ) {
            if(i == nums.length-1 || nums[i] != nums[i+1]) {
                 ans[index++] = nums[i];
                 i++;
            } else {
                i += 2;
            }
           
        }
        return ans;
    }
}