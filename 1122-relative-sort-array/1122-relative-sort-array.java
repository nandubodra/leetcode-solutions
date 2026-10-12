class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int[] ans = new int[arr1.length];
        int idx = 0;
      for(int i=0; i< arr2.length; i++) {
        for(int j=0; j < arr1.length; j++) {
            if(arr1[j] == arr2[i]) {
               ans[idx] = arr1[j];
               idx++;
               arr1[j] = -1;
            } 
         }
      }
     Arrays.sort(arr1);
     for(int i =0; i<arr1.length;i++) {
        if(arr1[i] != -1) {
            ans[idx] = arr1[i];
            idx++;
        }
     }
     return ans;
    }
}