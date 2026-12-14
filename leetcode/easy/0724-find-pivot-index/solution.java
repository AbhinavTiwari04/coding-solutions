class Solution {
    public int pivotIndex(int[] nums) {
        int len=nums.length;
        if(len==1)return 0;
        int l[]=new int[len];
        int r[]=new int[len];
        int i=1,j=len-2;
        l[0]=nums[0];
        r[len-1]=nums[len-1];
        while(i<=len-2 && j>=0){
            l[i]=nums[i]+l[i-1];
            r[j]=nums[j]+r[j+1];
            i++;j--;
        }
        if(len>=2 && r[1]==0)return 0;
        for(i=1;i<len-1;i++){
            if(l[i-1]==r[i+1])return i;
        }
        if(len>=2 && l[len-2]==0)return len-1;
        return -1;
    }
}