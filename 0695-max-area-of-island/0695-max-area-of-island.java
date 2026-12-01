class Solution {
    int r,c;
    public int maxAreaOfIsland(int[][] grid) {
         r=grid.length;
        c=grid[0].length;
        int maxarea=0;
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(grid[i][j]==1){
                    int currarea=dfs(i,j,grid);
                    maxarea=Math.max(maxarea,currarea);
                    
                }
            }
        }
        return maxarea;
    }
    private int dfs(int i,int j,int[][] grid){
        if(i<0|| i>=r || j<0 || j>=c || grid[i][j]==0) return 0;
        grid[i][j]=0;
       int up =dfs(i-1,j,grid);
       int down =dfs(i+1,j,grid);
       int left= dfs(i,j-1,grid);
        int right= dfs(i,j+1,grid);
        return 1+up+down+left+right;
    }
}