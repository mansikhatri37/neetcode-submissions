class Solution {

    int[][] directions = {
        {-1, 0},
        {1, 0},
        {0, 1},
        {0, -1}
    };

    public boolean isSafe(int x, int y,char[][] grid){

        int n = grid.length;
        int m = grid[0].length;

        if(x >= 0 && x < n && y >= 0 && y < m){
            return true;
        }

        return false;
    }
    public void dfs(char[][] grid, boolean[][] visited, int i , int j){

        if(visited[i][j] == true){
            return;
        }

        visited[i][j] = true;

        //visit all neighbours
        for(int []dir: directions){
            int x = i + dir[0];
            int y = j + dir[1];

            if(isSafe(x,y, grid) && !visited[x][y] && grid[x][y] == '1'){
                dfs(grid, visited, x, y);
            }
        }

    }
    public int numIslands(char[][] grid) {

        int count = 0;

        int n = grid.length;
        int m = grid[0].length;
        
        boolean[][] visited = new boolean[n][m];
        
        for(int i = 0 ; i < n ; i++){
            Arrays.fill(visited[i], false);
        }

        for(int i = 0 ; i < n ; i++){
            for(int j = 0 ; j < m ; j++){
                if(grid[i][j] == '1' && !visited[i][j]){
                    dfs(grid, visited, i , j);
                    count++;
                }
            }
        }

        return count;
    }
}
