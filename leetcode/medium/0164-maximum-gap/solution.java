class Solution {
    public int maximumGap(int[] nums) {
       if(nums.length==2)return Math.abs(nums[0]-nums[1]);
       Arrays.sort(nums);
       int gap=0;
       for(int i=1;i<nums.length-1;i++)
        gap=Math.max(gap, Math.max(nums[i]-nums[i-1], nums[i+1]-nums[i]));
       return gap;
    }
}