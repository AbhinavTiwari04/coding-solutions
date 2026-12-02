class Solution {
    public double trimMean(int[] arr) {
        int small=(int)(arr.length*0.05);
        int big=small;
        PriorityQueue<Integer>pq=new PriorityQueue<>();
        for(int k:arr){
            pq.offer(k);
        }
        while(small-->0){
            pq.poll();
        }
        PriorityQueue<Integer>p=new PriorityQueue<>(Collections.reverseOrder());
        while(!pq.isEmpty())
            p.offer(pq.poll());
        while(big-->0){
            p.poll();
        }
        double count=p.size(), sum=0;
        while(!p.isEmpty())
            sum+=p.poll();
        
        return sum/count;
    }
}