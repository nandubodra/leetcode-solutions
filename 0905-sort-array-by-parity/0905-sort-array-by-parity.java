// class Solution {
//     public int[] sortArrayByParity(int[] nums) {
//         int n = nums.length;
//         int[] arr = new int[n];
//         int index=0;
//         for(int i=0;i<n;i++) {
//         if(nums[i]%2 == 0) {
//            arr[index] = nums[i];
//            index++;
//         } 

//          if(nums[i]%2 != 0) {
//             arr[index++] = nums[i];
//          }
        
//      }
//      return arr;
//     }
// }

class Solution {
    public int[] sortArrayByParity(int[] nums) {
       int L = 0;
       for(int i=0; i<nums.length;i++) {
        if(nums[i]%2 == 0) {
            int temp = nums[L];
            nums[L] = nums[i];
            nums[i] = temp;
            L++;
        }

       }
       return nums;
    }
}