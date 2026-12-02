class Solution {
    public double trimMean(int[] arr) {
        int five=(int)(arr.length*0.05);
        Arrays.sort(arr);
        double sum=0,count=0;
        for(int i=five;i<arr.length-five;i++){
            count++;
            sum+=arr[i];
        }
        return sum/count;
    }
}