class Solution {
    public boolean isValidSudoku(char[][] board) {
        // we can use a row Set to check for row validitiy
        // we can use col Set to check for col validitity
        // we also need a square map
        int N = board.length;
        HashMap<Integer, HashSet<Character>> rowSet = new HashMap<>();
        HashMap<Integer, HashSet<Character>> colSet = new HashMap<>();
        HashMap<String, HashSet<Character>> squareSet = new HashMap<>();

        for(int i = 0; i < N; i++) {
            rowSet.put(i, new HashSet<>());
            colSet.put(i, new HashSet<>());
        }

        for(int row = 0; row < N; row++) {
            for(int col = 0; col < N; col++) {
                char value = board[row][col];

                if(value == '.') {
                    continue;
                }

                String key = String.format("%d,%d", row/3, col/3);

                if(squareSet.get(key) == null) {
                    squareSet.put(key, new HashSet<>());
                }

                // check if our row has this value
                if(rowSet.get(row).contains(value)) {
                    return false;
                }
                if(colSet.get(col).contains(value)) {
                    return false;
                }
                if(squareSet.get(key).contains(value)) {
                    return false;
                }

                rowSet.get(row).add(value);
                colSet.get(col).add(value);
                squareSet.get(key).add(value);
            }
        }

        return true;
    }
}
