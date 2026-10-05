class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int n = nums.length;
        Arrays.sort(nums);
        List<Integer> missingNumbers = new ArrayList<>();
         for(int arr : nums ) {
            set.add(arr);
         }
        for(int i=1;i<=n;i++) {
            if(!set.contains(i) ) {
               missingNumbers.add(i);
            }
        }
        return missingNumbers;
    }
}