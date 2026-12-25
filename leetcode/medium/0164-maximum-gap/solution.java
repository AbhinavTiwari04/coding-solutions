class Solution {
    public int maximumGap(int[] nums) {
       if(nums.length==2)return Math.abs(nums[0]-nums[1]);
       Arrays.sort(nums);
       if(nums.length==3){
        return Math.max(nums[1]-nums[0], nums[2]-nums[1]);
       }
       int gap=0;
       for(int i=1;i<nums.length-1;i++){
        int left=Math.abs(nums[i]-nums[i-1]);
        int right=Math.abs(nums[i]-nums[i+1]);
        gap=Math.max(gap, Math.max(left,right));
       } 
       return gap;
    }
}