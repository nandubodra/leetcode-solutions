class Solution {
    public int getCommon(int[] nums1, int[] nums2) {
        
        // ye bhi ho sakta hai pr esme unnecessary sorting use hone ke karan ye shii nhi rhega....

        // int[] nums = IntStream.concat(Arrays.stream(nums1), Arrays.stream(nums2)).toArray();
        // Arrays.sort(nums);
        // for(int i= 0; i<nums.length-1;i++) {
        //     if(nums[i] == nums[i+1]) {
        //         return nums[i];
                
        //     }
        // }
        // return -1;
         
         int i = 0;
         int j = 0;

        while (i < nums1.length && j < nums2.length) {
           if (nums1[i] == nums2[j])
                return nums1[i];
           else if (nums1[i] < nums2[j])
                    i++;
                  else
                     j++;
        }
        return -1;
    }
}