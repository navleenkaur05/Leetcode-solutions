class Solution {
    private int r, c;
    private int origColor, newColor;

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        r = image.length;
        c = image[0].length;
        origColor = image[sr][sc];
        newColor = color;

        if (origColor == newColor) {
            return image;
        }

        dfs(sr, sc, image);
        return image;
    }

    private void dfs(int i, int j, int[][] image) {
        if (i < 0 || i >= r || j < 0 || j >= c || image[i][j] != origColor) {
            return;
        }

        image[i][j] = newColor;

        dfs(i - 1, j, image);
        dfs(i + 1, j, image);
        dfs(i, j - 1, image);
        dfs(i, j + 1, image);
    }
}