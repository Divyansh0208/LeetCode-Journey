class Solution {
    public int largestMagicSquare(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[][] rowSum = new int[m][n + 1], colSum = new int[m + 1][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                rowSum[i][j + 1] = rowSum[i][j] + grid[i][j];
                colSum[i + 1][j] = colSum[i][j] + grid[i][j];
            }
        }
        int maxPossible = m;
        if (n < m) maxPossible = n;
        for (int k = maxPossible; k > 1; k--) {
            for (int i = 0; i <= m - k; i++) {
                for (int j = 0; j <= n - k; j++) {                  
                    int target = rowSum[i][j + k] - rowSum[i][j];
                    boolean isMagic = true;
                    for (int r = i; r < i + k; r++) {
                        if (rowSum[r][j + k] - rowSum[r][j] != target) {
                            isMagic = false;
                            break;
                        }
                    }
                    if (!isMagic) continue;
                    for (int c = j; c < j + k; c++) {
                        if (colSum[i + k][c] - colSum[i][c] != target) {
                            isMagic = false;
                            break;
                        }
                    }
                    if (!isMagic) continue;
                    int d1 = 0;
                    for (int x = 0; x < k; x++) d1 += grid[i + x][j + x];
                    if (d1 != target) continue;
                    int d2 = 0;
                    for (int x = 0; x < k; x++) d2 += grid[i + x][j + k - 1 - x];
                    if (d2 != target) continue;
                    return k;
                }
            }
        }
        return 1;
    }
}