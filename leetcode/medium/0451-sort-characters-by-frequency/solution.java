class Solution {
    public String frequencySort(String s) {
        HashMap<Character, Integer>mp=new HashMap<>();
        Character arr[]=new Character[s.length()];
        for(int i=0;i<s.length();i++){
            arr[i]=s.charAt(i);
            mp.put(arr[i], mp.getOrDefault(arr[i],0)+1);
        }
        Arrays.sort(arr, (a,b)->{
            if(!mp.get(a).equals(mp.get(b)))
            return -mp.get(a)+mp.get(b);
            else return b-a;
           });
        StringBuilder sb=new StringBuilder();
        for(Character x: arr){
            sb.append(x);
        }
        return sb.toString();
    }
}