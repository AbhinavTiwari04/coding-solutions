class Solution {
    public boolean isPrefixString(String si, String[] words) {
       Stack<Character> st=new Stack<>();
       for(int i=si.length()-1;i>=0;i--)
        st.push(si.charAt(i));
       for(String s:words){
        for(char k:s.toCharArray()){
            if(!st.isEmpty() && st.peek()==k)st.pop();
            else return false;
        }
        if(st.isEmpty())return true;
       }
       if(!st.isEmpty())return false;
       return true; 
    }
}