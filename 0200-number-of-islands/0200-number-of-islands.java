class Solution {
    int r,c;
    public int numIslands(char[][] grid) {
        r= grid.length;
        c=grid[0].length;
        int islands=0;
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(grid[i][j]=='1'){
                    islands++;
                    dfs(i,j,grid);
                }
            }
        }
        return islands;
    }
    private void dfs(int i, int j, char[][] grid){
        if(i < 0  || i >= r || j < 0 || j >= c || grid[i][j] == '0' ) return;
        grid[i][j]='0';
        dfs(i-1,j,grid);
        dfs(i+1,j,grid);
        dfs(i,j-1,grid);
        dfs(i,j+1,grid);
    }
}