class Solution {
    public long subArrayRanges(int[] arr) {
        int n=arr.length;
        long sum=0;
        for(int i=0;i<n;i++){
            long min=Long.MAX_VALUE;
            long max=Long.MIN_VALUE;
            for(int j=i;j<n;j++){
                min=Math.min(min,arr[j]);
                max=Math.max(arr[j],max);
                long diff=max-min;
                sum+=diff;
            }
            
        }
        return sum;
    }
}