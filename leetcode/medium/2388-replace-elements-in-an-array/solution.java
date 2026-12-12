class Solution {
    public int[] arrayChange(int[] nums, int[][] o) {
        Map<Integer,Integer>mp=new HashMap<>();

        for(int i=0;i<nums.length;i++)
            mp.put(nums[i],i);
        
        for(int a[]:o){
            int k=mp.get(a[0]);
            nums[k]=a[1];
            mp.put(a[1],k);
            // mp.remove(k);
        }
        return nums;
    }
}