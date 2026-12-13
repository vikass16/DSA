class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);

        int start = 0;
        int end = 0;
        while(start < g.length && end < s.length){
            if(g[start] <= s[end]){
                start++;
            }
            end++;
        }
        return start;
    }
}