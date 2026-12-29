class Solution {
    public boolean checkGoodInteger(int n) {
        int net=0;
        while(n>0){
            int t=n%10;
            n/=10;
            net+=t*t-t;
        }
        return net>=50?true:false;        
    }
}