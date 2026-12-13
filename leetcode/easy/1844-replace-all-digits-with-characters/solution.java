class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        sb.append(s.charAt(0));
        int p=0;
        char x='1',y='2';
        for(int i=1;i<s.length();i++){
        x=s.charAt(i);
        if(i%2==0)
        sb.append(x);
        else{
            y=s.charAt(i-1);
            p=Integer.parseInt(x+"");
            sb.append((char)(y+p)+"");
        }
        }
        return sb.toString();
    }
}