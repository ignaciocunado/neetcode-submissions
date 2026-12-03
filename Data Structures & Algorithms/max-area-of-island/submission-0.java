class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int res = 0;

        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[0].length; j++) {
                if(grid[i][j] == 1) {
                    res = Math.max(res, traverse(grid, i, j));
                }
            }
        }

        return res;
    }

    private int traverse(int[][] grid, int i, int j) {
        if(i < 0 || j < 0 || i >= grid.length || j >= grid[0].length) {
            return 0;
        }

        if(grid[i][j] == 0){
            return 0;
        }

        int size = 1;
        grid[i][j] = 0;

        size += traverse(grid, i + 1, j);
        size += traverse(grid, i, j + 1);
        size += traverse(grid, i - 1, j);
        size += traverse(grid, i, j - 1);

        return size;
    }
}
