class Solution {
    public int equalPairs(int[][] grid) {
        int n = grid.length;

        int[][] result = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                result[i][j] = grid[j][i];
            }
        }

        int count = 0;
        for (int i=0;i<n;i++) {
            for (int j=0;j<n;j++) {
                if (Arrays.equals(grid[i], result[j])) {
                    count++;
                }
            }
        }

        return count;
    }
}