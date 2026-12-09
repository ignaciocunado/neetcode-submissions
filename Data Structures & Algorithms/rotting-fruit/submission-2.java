class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> q = new LinkedList<>();
        int res = 0;
        int goodFruits = 0;
        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[0].length; j++) {
                if(grid[i][j] == 2) {
                    q.add(new int[]{i, j});
                }
                else if(grid[i][j] == 1) {
                    goodFruits++;
                }
            }
        }

        if(goodFruits == 0) {
            return 0;
        }

        while(! q.isEmpty()) {
            int n = q.size();
            for(int i = 0; i < n; i++) {
                int[] pos = q.poll();

                if(pos[0] > 0 && grid[pos[0] - 1][pos[1]] == 1) {
                    grid[pos[0] - 1][pos[1]] = 2;
                    goodFruits--;
                    q.add(new int[]{pos[0] - 1, pos[1]});
                }
                if(pos[0] < grid.length - 1 && grid[pos[0] + 1][pos[1]] == 1) {
                    grid[pos[0] + 1][pos[1]] = 2;
                    goodFruits--;
                    q.add(new int[]{pos[0] + 1, pos[1]});
                }
                if(pos[1] > 0 && grid[pos[0]][pos[1] - 1] == 1) {
                    grid[pos[0]][pos[1] - 1] = 2;
                    goodFruits--;
                    q.add(new int[]{pos[0], pos[1] - 1});
                }
                if(pos[1] < grid[0].length - 1 && grid[pos[0]][pos[1] + 1] == 1) {
                    grid[pos[0]][pos[1] + 1] = 2;
                    goodFruits--;
                    q.add(new int[]{pos[0], pos[1] + 1});
                }
            }

            if(! q.isEmpty()) {
                res++;
            }
        }

        if(goodFruits != 0) {
            return -1;
        }

        return res;
    }
}