class Solution {

    int[][] directions = {
        {-1, 0},
        {1, 0},
        {0, 1},
        {0, -1}
    };

    public boolean isSafe(int x, int y, int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        return x >= 0 && x < n && y >= 0 && y < m;
    }

    public int dfs(int[][] grid, boolean[][] visited, int i, int j) {

        if (visited[i][j]) {
            return 0;
        }

        visited[i][j] = true;

        int count = 1;

        for (int[] dir : directions) {
            int x = i + dir[0];
            int y = j + dir[1];

            if (isSafe(x, y, grid) &&
                !visited[x][y] &&
                grid[x][y] == 1) {

                count += dfs(grid, visited, x, y);
            }
        }

        return count;
    }

    public int maxAreaOfIsland(int[][] grid) {

        if (grid == null || grid.length == 0) {
            return 0;
        }

        int maxArea = 0;

        int n = grid.length;
        int m = grid[0].length;

        boolean[][] visited = new boolean[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (grid[i][j] == 1 && !visited[i][j]) {

                    int area = dfs(grid, visited, i, j);

                    maxArea = Math.max(area, maxArea);
                }
            }
        }

        return maxArea;
    }
}