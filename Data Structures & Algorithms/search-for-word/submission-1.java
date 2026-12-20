class Solution {
    public boolean exist(char[][] board, String word) {
        int n = board.length;
        int m = board[0].length;
        int len = word.length();
        boolean[][] visited = new boolean[n][m];

        for(int i = 0 ; i < n ; i++) {
            for(int j = 0 ; j < m ; j++) {
                if(board[i][j] == word.charAt(0)) {
                    visited[i][j] = true;
                    if(dfs(board, visited, i, j, 1, word)) {
                        return true;
                    }
                    visited[i][j] = false;
                }
            }
        }
        return false;
    }

    public boolean dfs(char[][] board, boolean[][] visited, int i, int j, int index, String word) {
        int n = board.length;
        int m = board[0].length;

        if(index == word.length()) {
            return true;
        }
        int[][] dirs = new int[][]{{1,0}, {-1,0}, {0,-1}, {0,1}};

        for(int[] dir : dirs) {
            int newR = i + dir[0];
            int newC = j + dir[1];

            if(newR >= 0 && newC >= 0 && newR < n && newC < m && !visited[newR][newC]) {
                if(board[newR][newC] == word.charAt(index)) {
                    visited[newR][newC] = true;
                    if(dfs(board, visited, newR, newC, index+1, word)) {
                        return true;
                    }
                    visited[newR][newC] = false;
                }
            }
        }
        return false;
    }
}
