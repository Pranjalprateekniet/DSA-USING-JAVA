class Solution {
    public double extremumRatioSum(int[] arr) {
        int n=arr.length;
        double ans=0;
        for(int i=0;i<n;i++){
            int min=arr[i];
            int max=arr[i];
            for(int j=i;j>=0;j--){
                min=Math.min(arr[j],min);
                max=Math.max(arr[j],max);
                ans+=(double)max/min;
            }
        }
        return ans;
    }
}