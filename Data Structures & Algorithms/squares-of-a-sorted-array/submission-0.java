class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int l =0;
        int r =n-1;

        int res[] = new int[n];
        int resIndex = n-1;

        while(l <= r){
            if(Math.abs(nums[l]) < Math.abs(nums[r])){
                res[resIndex] = nums[r] * nums[r];
                r--;
            }
            else{
                res[resIndex] = nums[l] * nums[l];
                l++;
            }
            resIndex--;
        }
        return res;
    }
}