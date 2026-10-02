class Solution {
    public int firstMissingPositive(int[] nums) {
     int missing = 1;
     Arrays.sort(nums);
     for (int num : nums) {

            if (num < missing) {
                continue;
            }

            if (num == missing) {
                missing++;
            }

            if (num > missing) {
                break;
            }
        }
       return missing;
    }
}