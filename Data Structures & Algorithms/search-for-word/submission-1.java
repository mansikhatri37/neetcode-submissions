
class Solution {

    int[][] directions = {
        {-1, 0},  // up
        {1, 0},   // down
        {0, -1},  // left
        {0, 1}    // right
    };

    public boolean isValid(int x, int y, char[][] board) {
        return x >= 0 && x < board.length &&
               y >= 0 && y < board[0].length;
    }

    public boolean dfs(char[][] board, String word,
                       int idx, int x, int y) {

        // Current cell doesn't match
        if (board[x][y] != word.charAt(idx)) {
            return false;
        }

        // We matched the entire word
        if (idx == word.length() - 1) {
            return true;
        }

        // Mark current cell as visited
        char temp = board[x][y];
        board[x][y] = '#';

        // Explore four directions
        for (int[] dir : directions) {

            int new_x = x + dir[0];
            int new_y = y + dir[1];

            if (isValid(new_x, new_y, board) &&
                board[new_x][new_y] != '#') {

                if (dfs(board, word, idx + 1, new_x, new_y)) {
                    board[x][y] = temp;
                    return true;
                }
            }
        }

        // Backtrack: restore original character
        board[x][y] = temp;

        return false;
    }

    public boolean exist(char[][] board, String word) {

        int rows = board.length;
        int cols = board[0].length;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (board[i][j] == word.charAt(0)) {

                    if (dfs(board, word, 0, i, j)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }
}
