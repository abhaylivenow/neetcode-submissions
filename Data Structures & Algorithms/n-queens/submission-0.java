class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();

        char[][] board = new char[n][n];
        for(int i = 0 ; i < n ; i++) {
            for(int j = 0 ; j < n ; j++) {
                board[i][j] = '.';
            }
        }

        solve(n, ans, 0, board);

        return ans;    
    }

    public void solve(int n, List<List<String>> ans, int col, char[][] board) {
        if(col == n) {
            List<String> miniAns = new ArrayList<>();
            for(char[] cArray : board) {
                StringBuilder sb = new StringBuilder();
                for(char c : cArray) {
                    sb.append(c);
                }
                miniAns.add(sb.toString());
            }
            ans.add(miniAns);
            return;
        }

        for(int row = 0 ; row < n ; row++) {
            if(canPlace(n, col, board, row)) {
                board[row][col] = 'Q';
                solve(n, ans, col+1, board);
                board[row][col] = '.';
            }
        }
    }

    public boolean canPlace(int n, int col, char[][] board, int row) {

    // Check left side of current row
    for (int c = 0; c < col; c++) {
        if (board[row][c] == 'Q') {
            return false;
        }
    }

    // Check upper-left diagonal
    int r = row - 1;
    int c = col - 1;

    while (r >= 0 && c >= 0) {
        if (board[r][c] == 'Q') {
            return false;
        }
        r--;
        c--;
    }

    // Check lower-left diagonal
    r = row + 1;
    c = col - 1;

    while (r < n && c >= 0) {
        if (board[r][c] == 'Q') {
            return false;
        }
        r++;
        c--;
    }

    return true;
}
}
