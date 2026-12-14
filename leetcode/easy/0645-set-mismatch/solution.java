class Solution {
    public int[] findErrorNums(int[] nums) {
        HashSet<Integer>hs=new HashSet<>();
        int mis=0,val=0;
        for(int n:nums)
            if(hs.contains(n)){
                mis=n;
            }else
                hs.add(n);
        for(int i=1;i<=nums.length;i++)
            if(!hs.contains(i)){
                val=i;
                break;
            }
        return new int[]{mis,val};
    }
}