class Solution {
    public String replaceDigits(String s) {
        if(s.length()<=1)return s;
        StringBuilder sb=new StringBuilder(s);
        for(int i=1;i<sb.length();i+=2){
            sb.setCharAt(i,shift(sb.charAt(i-1),sb.charAt(i)-48));
        }
        return sb.toString();
    }
    public char shift(char c, int x){
        return (char)(c+x);
    }
}