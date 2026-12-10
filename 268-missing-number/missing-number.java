class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length+1;
        int sum =0;
        int actualSum = 0;
        for(int i=0; i<n; i++){
            sum += i;
        }
        for(int i=0; i<nums.length; i++){
            actualSum += nums[i];
        }

        return sum - actualSum;
    }
}