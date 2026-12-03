class Solution {
    public int numIslands(char[][] grid) { // count connected components
        int res = 0;

        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[0].length; j++) {
                if(grid[i][j] == '1') {
                    res += 1;
                    traverse(grid, i, j);
                }
            }
        }

        return res;
    }

    private void traverse(char[][] grid, int i, int j) {
        if(i >= grid.length || j >= grid[0].length || i < 0 || j < 0 || grid[i][j] == '0') {
            return;
        }

        grid[i][j] = '0';

        traverse(grid, i + 1, j);
        traverse(grid, i - 1, j);
        traverse(grid, i, j + 1);
        traverse(grid, i, j - 1);
    }
}
