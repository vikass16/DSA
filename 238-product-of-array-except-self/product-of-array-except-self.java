class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] mul = new int[n];
        for(int i=0; i<n; i++){
            mul[i] = 1;
        }

        int left = 1;
        for(int i=0; i<n; i++){
            mul[i] *= left;
            left *= nums[i];
        }

        int right = 1;
        for(int i=n-1; i>=0; i--){
            mul[i] *= right;
            right *= nums[i];
        }
        return mul;
    }
}