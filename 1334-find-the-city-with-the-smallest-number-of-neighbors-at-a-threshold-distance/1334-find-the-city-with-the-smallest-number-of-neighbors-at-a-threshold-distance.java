class Solution {
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        int[][] adjmat=new int[n][n];
        for(int[] row :  adjmat)
            Arrays.fill(row,Integer.MAX_VALUE);
        for(int i = 0; i < n; i++)
            adjmat[i][i] = 0;
        for(int[] it: edges){
            adjmat[it[0]][it[1]]=it[2];
            adjmat[it[1]][it[0]]=it[2];

        }
        for(int k=0;k<n;k++){
            for(int i=0;i<n;i++){
                for(int j=0;j<n;j++){
                    if(adjmat[i][k] != Integer.MAX_VALUE &&
   adjmat[k][j] != Integer.MAX_VALUE) {

    adjmat[i][j] = Math.min(adjmat[i][j],
                            adjmat[i][k] + adjmat[k][j]);
}
                }
            }
        }
        int mincount=Integer.MAX_VALUE;
        int ans=-1;
        for(int i=0;i<n;i++){
            int count=0;
            for(int j=0;j<n;j++){
                if(i!=j && adjmat[i][j]<=distanceThreshold)
                    count++;
            }
        if(count<mincount){
            mincount=count;
            ans=i;
        }
        else if(count==mincount)
            ans=i;
        }
        return ans;
    }
}