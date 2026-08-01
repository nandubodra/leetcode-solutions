class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int[] arr = IntStream.concat(Arrays.stream(nums1), Arrays.stream(nums2)).toArray();
        Arrays.sort(arr);
        int n = arr.length;
        if(n % 2 == 0) {
           return (arr[n/2 - 1] + arr[n/2]) / 2.0;
        }

          return arr[n/2];
    }
}