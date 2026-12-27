class Solution {
    public int numEnclaves(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        boolean vis[][]=new boolean[n][m];
        int c=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if((grid[i][j]==1) && (i==0 || i==n-1 || j==0 || j==m-1))
                    dfs(i,j,vis,grid);
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(!vis[i][j] && grid[i][j]==1)
                {
                    c++;
                }
            }
        }
        return c;
    }
    private static boolean isvalid(int i,int j,int n,int m){
        if(i<0 || i>=n || j<0 || j>=m)
            return false;
        return true;
    }
    private static void dfs(int i,int j,boolean[][] vis,int[][] grid){
        int n=grid.length;
        int m=grid[0].length;
        vis[i][j]=true;
        int delrow[]={-1,0,1,0};
        int delcol[]={0,1,0,-1};
        for(int k=0;k<4;k++){
            int nr=delrow[k]+i;
            int nc=delcol[k]+j;
            if(isvalid(nr,nc,n,m) && !vis[nr][nc] && grid[nr][nc]==1)
                dfs(nr,nc,vis,grid);
        }

    }
}