class Solution {
    public int maximumGap(int[] nums) {
       Arrays.sort(nums);
       int gap=0;
       for(int i=1;i<nums.length-2;i++){
        int left=Math.abs(nums[i]-nums[i-1]);
        int right=Math.abs(nums[i]-nums[i+1]);
        gap=Math.max(gap, Math.max(left,right));
       } 
       return gap;
    }
}