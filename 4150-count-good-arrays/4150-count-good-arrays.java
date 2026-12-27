class Solution {
    public int countGoodArrays(int[] arr) {
        int n=arr.length;
        int mod=1000000007;
        long dp[]=new long[102];
        for(int i=1;i<=arr[0];i++)
            dp[i]=1;
        for(int i=1;i<n;i++){
            long[] nums=new long[102];
            for(int j=1;j<=arr[i];j++){
                nums[j]=(dp[j-1]+dp[j]+dp[j+1])%mod;
            }
            dp=nums;
        }
        long ans=0;
        for(int i=0;i<=100;i++){
            ans=(ans+dp[i])%mod;
        }
        return (int)ans;
    }
}