
class Solution {
    public int numIslands(char[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        int count = 0;

        Queue<int[]> q = new LinkedList<>();

        // Check every cell
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {

                // Found a new island
                if(grid[i][j] == '1') {

                    count++;

                    q.add(new int[]{i, j});
                    grid[i][j] = '0';

                    // BFS
                    while(!q.isEmpty()) {

                        int[] cell = q.poll();

                        int r = cell[0];
                        int c = cell[1];

                        // UP
                        if(r > 0 && grid[r-1][c] == '1') {
                            q.add(new int[]{r-1, c});
                            grid[r-1][c] = '0';
                        }

                        // DOWN
                        if(r < n-1 && grid[r+1][c] == '1') {
                            q.add(new int[]{r+1, c});
                            grid[r+1][c] = '0';
                        }

                        // LEFT
                        if(c > 0 && grid[r][c-1] == '1') {
                            q.add(new int[]{r, c-1});
                            grid[r][c-1] = '0';
                        }

                        if(c < m-1 && grid[r][c+1] == '1') {
                            q.add(new int[]{r, c+1});
                            grid[r][c+1] = '0';
                        }
                    }
                }
            }
        }

        return count;
    }
}
