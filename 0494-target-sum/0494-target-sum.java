class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        return solve(nums, 0, 0, target);
    }
    public int solve(int[] nums, int idx, int sum, int target) {
        if(idx == nums.length) {
            return sum == target?1:0;
        }
        int positive = solve(nums, idx+1, sum+nums[idx], target);
        int negative = solve(nums, idx+1, sum-nums[idx], target);
        return positive + negative;
    }
}