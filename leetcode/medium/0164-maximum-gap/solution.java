class Solution {
    public int maximumGap(int[] nums) {
       int len=nums.length;
       Arrays.sort(nums);
       if(len==2)return nums[1]-nums[0];
       int gap=0;
       for(int i=1;i<len;i++)
        gap=Math.max(gap, nums[i]-nums[i-1]);
       if(len>2)
        gap=Math.max(gap,nums[1]-nums[0]);    
       return gap;
    }
}