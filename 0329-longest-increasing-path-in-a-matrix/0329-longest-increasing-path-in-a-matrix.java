class Solution {
    int[][]dp;
    public int longestIncreasingPath(int[][] matrix) {
        if (matrix == null || matrix.length == 0 ||
            matrix[0].length == 0) {
            return 0;
        }

        int row = matrix.length;
        int col = matrix[0].length;

        if (row == 1 && col == 1) {
            return 1;
        }

        dp = new int[row][col];

        for (int i = 0; i < row; i++) {
            Arrays.fill(dp[i], -1);
        }

        int max = 1;

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                int cur = bfs(matrix, i, j, dp);
                dp[i][j] = cur;
                max = Math.max(cur, max);
            }
        }

        return max;
    }

    public int bfs(int[][] matrix, int x, int y, int[][] dp) {
        if (dp[x][y] != -1) {
            return dp[x][y];
        }

        int[][] dirs = {
            {-1, 0}, {1, 0}, {0, -1}, {0, 1}
        };

        int ans = 1;

        for (int[] dir : dirs) {
            int nx = x + dir[0];
            int ny = y + dir[1];

            if (nx >= 0 && nx < matrix.length &&
                ny >= 0 && ny < matrix[0].length &&
                matrix[nx][ny] > matrix[x][y]) {

                ans = Math.max(ans,
                    1 + bfs(matrix, nx, ny, dp));
            }
        }

        return dp[x][y] = ans;
    }
}