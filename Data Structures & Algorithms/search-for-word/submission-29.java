class Solution {
    private static final int[][] DIRECTIONS = {{-1,0}, {1, 0}, {0,-1}, {0,1}};

    boolean dfs(char[][] board, int row, int col, int index, String word) {
        if(index == word.length() - 1) {
            return true;
        }

        // mark cell as visited
        char v = board[row][col];
        board[row][col] = '#';

        for(int i = 0; i < DIRECTIONS.length; i++) {
            int nr = DIRECTIONS[i][0] + row;
            int nc = DIRECTIONS[i][1] + col;

            // check for out of bounds
            // and we need to make sure i < word.length
            if(nr < 0 || nr >= board.length || nc < 0 || nc >= board[0].length) {
                continue;
            }
            if(word.charAt(index + 1) != board[nr][nc]) {
                continue;
            }

            // explore 
            if(dfs(board, nr, nc, index + 1, word)) {
                board[row][col] = v;
                return true;
            }
        }


        board[row][col] = v;

        return false;
    }

    public boolean exist(char[][] board, String word) {
        // start at any word in the board. we cannot reuse it, so we need to backtrack
        // move vertically or horizontally
        int rows = board.length;
        int cols = board[0].length;

        for(int r = 0; r < rows; r++) {
            for(int c = 0; c < cols; c++) {
                if(board[r][c] == word.charAt(0) && dfs(board, r, c, 0, word)) {
                    return true;
                }
            }
        }

        return false;
    }
}
