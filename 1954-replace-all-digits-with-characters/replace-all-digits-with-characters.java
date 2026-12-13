class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<s.length()-1; i+=2){
            char ch = s.charAt(i);
            int chToadd = (int) s.charAt(i+1)-'0';
            char chAdd = (char)(ch+chToadd);
            sb.append(ch);
            sb.append(chAdd);
        }
         if (s.length() % 2 == 1) {
            sb.append(s.charAt(s.length() - 1));
        }
        return sb.toString();
    }
}