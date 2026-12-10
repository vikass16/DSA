class Solution {
    public int longestConsecutive(int[] nums) {
       Set<Integer> set = new HashSet<>();

       for(int n: nums){
        set.add(n);
       } 

       int max = 0;
       for(int n : set){
        if(!set.contains(n-1)){
            int currentElement = n;
            int currentStreak = 1;
            while(set.contains(currentElement+1)){
                currentElement++;
                currentStreak++;
            }
             max = Math.max(max, currentStreak);
        }
       }
       return max;
    }
}