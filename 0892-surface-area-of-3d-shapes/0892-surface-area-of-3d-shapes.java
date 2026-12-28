class Solution {
    public int surfaceArea(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int res=0;
        for(int i=0;i<n;i++){

            for(int j=0;j<m;j++){
                res+=getarea(grid,i,j);
            }
        }
        return res;
    }
    private static int getarea(int[][] grid,int i,int j){
        int th=grid[i][j];
        if(th==0)
            return 0;
        int area=2+(th*4);
        if(i>0)
            area-=Math.min(th,grid[i-1][j]);
        if(i<grid.length-1)
            area-=Math.min(th,grid[i+1][j]);
        if(j>0)
            area-=Math.min(th,grid[i][j-1]);
        if(j<grid[0].length-1)
            area-=Math.min(th,grid[i][j+1]);
        return area;
    }
}