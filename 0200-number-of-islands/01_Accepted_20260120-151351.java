class Solution {
    public int numIslands(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int count = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == '1') { // compare with '1'
                    count++;
                    dfs(grid, i, j);
                }
            }
        }

        return count;
    }

    void dfs(char[][] grid, int r, int c) {
        // boundary check
        if (r < 0 || c < 0 || r >= grid.length || c >= grid[0].length)
            return;

        // water or visited check
        if (grid[r][c] == '0')
            return;

        // mark as visited
        grid[r][c] = '0';

        // explore 4 directions
        dfs(grid, r + 1, c);
        dfs(grid, r - 1, c);
        dfs(grid, r, c + 1);
        dfs(grid, r, c - 1);
    }
}
