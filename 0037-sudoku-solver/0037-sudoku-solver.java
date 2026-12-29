class Solution {
    public void solveSudoku(char[][] board) {
        sudoko(0,board);
    }
    private boolean sudoko(int idx, char[][] mat) {
        if(idx == 81) {
            return true;
        }
        int row = idx / 9;
        int col = idx % 9;
        
        if(mat[row][col] != '.') {
            return sudoko(idx + 1, mat);
        }

        for(int i = 1; i <= 9; i++) {
            if(isSafe(row, col, mat, i)) {
                mat[row][col] = (char)(i + '0');
                boolean ans = sudoko(idx + 1, mat);
                if(ans == true) {
                    return true;
                }
                mat[row][col] = '.';
            }
        }
        return false;

    }

    private boolean isSafe(int row, int col, char[][] mat, int i) {
        for(int j = 0; j < 9; j++) {
            if(mat[row][j] == (char)(i + '0')) return false;
            if(mat[j][col] == (char)(i + '0')) return false;
            if(mat[3 * (row / 3) + j / 3][3 * (col / 3) + j % 3] == (char)(i + '0')) return false;
        }
        return true;
    }
}