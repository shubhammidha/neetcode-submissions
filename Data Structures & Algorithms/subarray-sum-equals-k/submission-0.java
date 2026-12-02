class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> prefixSum = new HashMap<>();

        int res = 0;
        int currSum = 0;

        prefixSum.put(0, 1);

        for(int i: nums){
            currSum += i;
            int diff = currSum - k;
            if(prefixSum.containsKey(diff)){
                res += prefixSum.get(diff);
            }
            prefixSum.put(currSum, prefixSum.getOrDefault(currSum, 0) + 1);
        }
        return res;
    }
}