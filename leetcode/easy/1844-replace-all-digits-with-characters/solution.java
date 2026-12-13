class Solution {
    public String replaceDigits(String s) {
        char sb[]=s.toCharArray();
        for(int i=1;i<sb.length;i++){
        if(i%2!=0){
            int p=sb[i]-'0';
            sb[i]=(char)(sb[i-1]+p);
        }
        }
        return new String(sb);
    }
}