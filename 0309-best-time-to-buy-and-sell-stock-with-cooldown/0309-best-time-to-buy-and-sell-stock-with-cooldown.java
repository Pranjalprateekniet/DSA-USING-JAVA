class Solution {
    private int[][] dp;
    public int maxProfit(int[] arr) {
        int n=arr.length;
        dp=new int[n][2];
        for(int i=0;i<n;i++)
            Arrays.fill(dp[i],-1);
        return solve(arr,0,0);
    }
    private int solve(int arr[],int day,int holding){
        // Your code goes here
        if(day>=arr.length)
            return 0;
        if(dp[day][holding]!=-1)
            return dp[day][holding];
        int profit=0;
        if(holding==1)
        {
            int sell=arr[day]+solve(arr,day+2,0);
            int hold=solve(arr,day+1,1);
            profit=Math.max(sell,hold);
        }
        else{
            int buy=-arr[day]+solve(arr,day+1,1);
            int idle=solve(arr,day+1,0);
            profit=Math.max(buy,idle);
        }
        return dp[day][holding]=profit;

    }
}
