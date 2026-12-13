class Solution {
    public String shiftingLetters(String s, int[] shifts) {
     for(int i=shifts.length-2;i>=0;i--)
        shifts[i]=(shifts[i]+shifts[i+1])%26;
     char a[]=s.toCharArray();
     for(int i=0;i<a.length;i++){
        a[i]=(char)('a'+(a[i]-'a'+shifts[i])%26);
     }
     return new String(a);   
    }
}