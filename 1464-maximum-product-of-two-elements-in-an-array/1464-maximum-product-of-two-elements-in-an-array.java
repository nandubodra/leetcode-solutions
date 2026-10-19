class Solution {
    public int maxProduct(int[] nums) {
        Arrays.sort(nums);
        for(int i=0; i<nums.length-1; i++) {
            if(nums[nums.length-1] >= nums[nums.length-2]) {
                return (nums[nums.length-1]-1)*(nums[nums.length-2]-1);
            }
        }
        return -1;
    }
}