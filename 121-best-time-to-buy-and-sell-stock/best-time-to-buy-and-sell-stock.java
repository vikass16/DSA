class Solution {
    public int maxProfit(int[] prices) {
        int minItem = Integer.MAX_VALUE;
        int maxProfit = 0;
        for(int currentItem : prices){
            minItem = Math.min(minItem, currentItem);
            maxProfit = Math.max(maxProfit, currentItem - minItem);
        }
        return maxProfit;
    }
}