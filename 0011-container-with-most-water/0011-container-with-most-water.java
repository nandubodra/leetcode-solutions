class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int maxWater = 0;
        int first = 0;
        int last = n-1;
        while(first < last) {
            int heights = Math.min(height[first], height[last]);
             int width = last - first;
             int currWater = heights*width;
             maxWater = Math.max(maxWater, currWater);
             
             if(height[first] < height[last]) {
                first++;
             }
             else {
                last--;
             }
        }
        return maxWater;
    }
}