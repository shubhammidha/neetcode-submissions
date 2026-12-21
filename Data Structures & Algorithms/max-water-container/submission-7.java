class Solution {
    public int maxArea(int[] heights) {
        int l = 0;
        int r = heights.length - 1;
        int water = 0;
        int maxWater = 0;

        while(l < r){
            water = Math.min(heights[l], heights[r]) * ( r - l);
            maxWater = Math.max(water, maxWater);

            if(heights[l] > heights[r]){
                r--;
            }else{
                l++;
            }
        }
        return maxWater;
    }
}
