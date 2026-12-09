class Solution {
    public int maxSubArray(int[] nums) {
        int globalMax = Integer.MIN_VALUE;
        int localMax = 0;
        for(int n : nums){
            localMax = Math.max(localMax+n, n);
            globalMax = Math.max(globalMax, localMax);
        }
        return globalMax;
    }
}