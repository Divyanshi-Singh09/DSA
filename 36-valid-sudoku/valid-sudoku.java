
class Solution {
    public boolean isValidSudoku(char[][] board) {

        // Rows, columns and 3x3 boxes
        boolean[][] rows = new boolean[9][9];
        boolean[][] cols = new boolean[9][9];
        boolean[][] boxes = new boolean[9][9];

        for (int i = 0; i < 9; i++) {

            for (int j = 0; j < 9; j++) {

                char ch = board[i][j];

                // Ignore empty cells
                if (ch == '.') {
                    continue;
                }

                // Convert character into index 0 to 8
                int num = ch - '1';

                // Find the 3x3 box index
                int boxIndex = (i / 3) * 3 + (j / 3);

                // Check duplicate
                if (rows[i][num] ||
                    cols[j][num] ||
                    boxes[boxIndex][num]) {

                    return false;
                }

                // Mark number as visited
                rows[i][num] = true;
                cols[j][num] = true;
                boxes[boxIndex][num] = true;
            }
        }

        return true;
    }
}
