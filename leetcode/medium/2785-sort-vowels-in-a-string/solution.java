class Solution {
    public String sortVowels(String s) {
        PriorityQueue<Character> pq=new PriorityQueue<>();
        char a[]=s.toCharArray();
        for(char x:a){
            if(x=='a' || x=='e' ||x=='i' ||x=='o' ||x=='u' ||x=='A' ||x=='E' ||x=='I' ||x=='O' ||x=='U')
                pq.offer(x);
        }
        for(int i=0;i<a.length;i++){
            char x=a[i];
            if(x=='a' || x=='e' ||x=='i' ||x=='o' ||x=='u' ||x=='A' ||x=='E' ||x=='I' ||x=='O' ||x=='U')
            a[i]=pq.poll();
        }
        return new String(a);
    }
}