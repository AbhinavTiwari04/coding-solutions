class Solution {
    public int[] arrayChange(int[] nums, int[][] o) {
        Map<Integer,Integer>mp=new HashMap<>();

        for(int i=0;i<nums.length;i++)
            mp.put(nums[i],i);
        
        for(int a[]:o){
            int k=a[0], v=a[1];
            nums[mp.get(k)]=v;
            mp.put(v,mp.get(k));
            mp.remove(k);
        }
        return nums;
    }
}