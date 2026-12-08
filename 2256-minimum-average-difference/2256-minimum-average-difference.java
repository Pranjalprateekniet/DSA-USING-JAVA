class Solution {
    public int minimumAverageDifference(int[] arr) {
        int n=arr.length;
        int ans=0;
        long total=0,left=0,best=Long.MAX_VALUE;
        for(int x  : arr)
            total+=x;
        for(int i=0;i<n;i++){
            left+=arr[i];
            long diff=Math.abs(left/(i+1)-(total-left)/Math.max(n-i-1,1));
            if(diff<best){
                best=diff;
                ans=i;
            }
        }
        return ans;
    }
}