class Solution {
    int c = 0;
    public int totalNQueens(int n) {
        boolean[] a = new boolean[n], b1 = new boolean[2 * n], b2 = new boolean[2 * n];
        backtrack(0, n, a, b1, b2);
        return c;
    }
    private void backtrack(int r, int n, boolean[] a, boolean[] b1, boolean[] b2) {
        if (r == n) {
            c++;
            return;
        }
        for (int col = 0; col < n; col++) {
            int ib1 = r - col + n, ib2 = r + col;
            if (!a[col] && !b1[ib1] && !b2[ib2]) {
                a[col] = true;
                b1[ib1] = true;
                b2[ib2] = true;
                backtrack(r + 1, n, a, b1, b2);
                a[col] = false;
                b1[ib1] = false;
                b2[ib2] = false;
            }
        }
    }
}