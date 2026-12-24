class Solution {
    public int firstMissingPositive(int[] nums) {
    int n = nums.length;
    
    // Step 1: Cyclic sort to place values in [1, n] at index (value - 1)
    int i = 0;
    while (i < n) {
        int correctIdx = nums[i] - 1;
        // Check range [1, n] and avoid infinite loop on duplicates
        if (nums[i] > 0 && nums[i] <= n && nums[i] != nums[correctIdx]) {
            int temp = nums[i];
            nums[i] = nums[correctIdx];
            nums[correctIdx] = temp;
        } else {
            i++;
        }
    }
    
    // Step 2: Scan for the first index that doesn't hold (i + 1)
    for (int j = 0; j < n; j++) {
        if (nums[j] != j + 1) {
            return j + 1;
        }
    }
    
    // If 1 through n are all present, the answer is n + 1
    return n + 1;
    }
}