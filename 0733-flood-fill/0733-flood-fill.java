class Solution {
    public int[][] floodFill(int[][] grid, int sr, int sc, int nc) {
        int n=grid.length;
        int m=grid[0].length;
        boolean[][] vis=new boolean[n][m];
        int ans[][]=grid;
        int ini=grid[sr][sc];
        dfs(grid,sr,sc,nc,ini,ans);
        return ans;
    }
    private static boolean isvalid(int i,int j,int n,int m){
        if(i<0 || i>=n || j<0 || j>=m)
            return false;
        return true;
    }
    private static void dfs(int grid[][],int sr,int sc,int nc,int ini,int[][] ans){
        int n=grid.length;
        int m=grid[0].length;
        ans[sr][sc]=nc;
        int delrow[]={-1,0,1,0};
        int delcol[]={0,1,0,-1};
        for(int i=0;i<4;i++){
            int newrow=delrow[i]+sr;
            int newcol=delcol[i]+sc;
            if(isvalid(newrow,newcol,n,m) && grid[newrow][newcol]==ini && ans[newrow][newcol]!=nc ){
                dfs(grid,newrow,newcol,nc,ini,ans);
            }
        }

    }
}