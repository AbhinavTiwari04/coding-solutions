class Solution {
    public int[] arrayChange(int[] nums, int[][] o) {
        Map<Integer, HashSet<Integer>>mp=new HashMap<>();

        for(int i=0;i<nums.length;i++){
            if(mp.containsKey(nums[i]))
                mp.get(nums[i]).add(i);
            else {
                HashSet<Integer>hs=new HashSet<>();
                hs.add(i);
                mp.put(nums[i],hs);
            }
        }
        
        for(int a[]:o){
            int k=a[0], v=a[1];
            HashSet<Integer>h=mp.get(k);
            for(Integer p:h){
                nums[p]=v;
            }
            // if(mp.containsKey(v))
            // mp.get(v).addAll(h);
            // else
            mp.put(v,h);
            mp.remove(k);
        }
        return nums;
    }
}