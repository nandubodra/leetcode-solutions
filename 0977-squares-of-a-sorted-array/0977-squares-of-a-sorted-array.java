class Solution {
    public int[] sortedSquares(int[] nums) {
        for (int i=0;i<nums.length;i++) {
            nums[i] = nums[i]*nums[i];
        }
        Arrays.sort(nums);
        return nums;
        
        // Single line code 
      /*  return Arrays.stream(nums)
        .map(x -> x*x)
        .toArray();  */

    }
}