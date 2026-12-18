class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n=nums.length;
        long[] prenums=new long[n+1];
        long[] precost=new long[n+1];
        long[] dp=new long[n+1];
        for(int i=0;i<n;i++){
            prenums[i+1]=prenums[i]+nums[i];
            precost[i+1]=precost[i]+cost[i];

        }
        for(int i=1;i<=n;i++){
            dp[i]=Long.MAX_VALUE;
            for(int j=0;j<i;j++){
                long curr=prenums[i]*(precost[i]-precost[j]);
                long extra=(long)k * (precost[n]-precost[j]);
                dp[i]=Math.min(dp[i],dp[j]+curr+extra);
            }
        }
        return dp[n];
    }
}