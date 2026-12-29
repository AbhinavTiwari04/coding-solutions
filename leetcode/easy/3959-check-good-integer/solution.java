class Solution {
    public boolean checkGoodInteger(int n) {
        if(n<8)return false;
        String p=n+"";
        int net=0,i=0,j=p.length()-1;
        while(i<=j){
            int n1=p.charAt(i++)-'0';
            int n2=p.charAt(j--)-'0';
            net+=(n1*n1)+(n2*n2)-n1-n2;
        }
        System.out.print(net);
        return net>=50?true:false;        
    }
}