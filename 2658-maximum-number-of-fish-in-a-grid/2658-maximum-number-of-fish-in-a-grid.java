class Solution {
    private int rows;
    private int cols;

    public int findMaxFish(int[][] grid) {
        this.rows = grid.length;
        this.cols = grid[0].length;
        int maxFish = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] > 0) {
                    maxFish = Math.max(maxFish, dfs(r, c, grid));
                }
            }
        }

        return maxFish;
    }

    private int dfs(int r, int c, int[][] grid) {
        if (r < 0 || r >= rows || c < 0 || c >= cols || grid[r][c] == 0) {
            return 0;
        }

        // Collect fish from the current water cell and mark it visited (land)
        int fish = grid[r][c];
        grid[r][c] = 0;

        fish += dfs(r - 1, c, grid);
        fish += dfs(r + 1, c, grid);
        fish += dfs(r, c - 1, grid);
        fish += dfs(r, c + 1, grid);

        return fish;
    }
}