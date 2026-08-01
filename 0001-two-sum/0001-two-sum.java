import java.util.HashMap;

class Solution {
    public int[] twoSum(int[] nums, int target) {

        HashMap<Integer, Integer> hash = new HashMap<Integer, Integer>();

        for (int i = 0; i < nums.length; i++) {

            Integer diff = target - nums[i];

            if (hash.containsKey(diff)) {
                int toReturn[] = { hash.get(diff), i };
                return toReturn;
            }

            hash.put(nums[i], i);
        }

        return null;
    }

    public static void main(String[] args) {

        Solution s = new Solution();

        int nums[] = {2, 7, 11, 15};
        int target = 9;

        int result[] = s.twoSum(nums, target);

        System.out.println(result[0] + " " + result[1]);
    }
}