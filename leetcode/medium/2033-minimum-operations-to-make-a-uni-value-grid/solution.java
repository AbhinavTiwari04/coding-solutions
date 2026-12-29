class Solution {
    public int minOperations(int[][] grid, int x) {
       //median approach
       int ans=0;
       List<Integer>l=new ArrayList<>();
       for(int a[]:grid){
        for(int p:a){
            l.add(p);
        }
       }
       Collections.sort(l);
       int len=l.size();
    //    System.out.println(len+" l1");
       int m= l.get(len/2-1);
      for(Integer k:l){
        if(k==m)continue;
        double p=0;
        if(k<m)
        p=(m-k)/x;
        else
        p=(k-m)/x;
        if(p<=0)return -1;
        ans+=p;
        String t=p+"";
        int id=t.indexOf(".");
        id+=1;
        System.out.print(m+" ");
        for(;id<t.length();id++){
            if(t.charAt(id)!='0')return -1;
        }
      }
      
        return ans;
    }
}