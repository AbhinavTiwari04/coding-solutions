class Solution {
    public void wiggleSort(int[] nums) {
     Arrays.sort(nums);   
     int b[]=nums.clone();
     int j=0;
     for(int i=0;i<nums.length;i+=2,j++){
        nums[i]=b[j];
     }
     for(int i=1;i<nums.length-1 && j<b.length;i+=2,j++){
        nums[i]=b[j];
     }
     for(int i=0;i<nums.length-1;i++)
        if(nums[i]==nums[i+1])
            specialCase(nums,i);
    }
    public void specialCase(int nums[],int end){
        Stack<Integer>st=new Stack<>();
        for(int i=0;i<=end;i++){
            st.push(nums[i]);
        }
        int si=end+1;
        for(int i=0;si<nums.length;i++,si++)
            nums[i]=nums[si];
        for(int e=nums.length-1;!st.isEmpty();e--)
            nums[e]=st.pop();
    }
}