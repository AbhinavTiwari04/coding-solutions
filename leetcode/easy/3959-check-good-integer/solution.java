class Solution {
    public boolean checkGoodInteger(int n) {
        int net=0;
        while(n>0){
            net+=(n%10)*(n%10)-(n%10);
            n/=10;
        }
        return net>=50?true:false;        
    }
}