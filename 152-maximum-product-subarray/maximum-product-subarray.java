class Solution {
    public int maxProduct(int[] nums) {
        int globalMax = nums[0];
        int localMax = nums[0];
        int localMin = nums[0];

        for(int i=1; i<nums.length; i++){
            int n = nums[i];

            int tempMax = Math.max(n, Math.max(localMax*n, localMin*n));
            int tempMin = Math.min(n, Math.min(localMax*n, localMin*n));

            localMax = tempMax;
            localMin = tempMin;
            globalMax = Math.max(globalMax, localMax);
        }
        return globalMax;
    }
}
