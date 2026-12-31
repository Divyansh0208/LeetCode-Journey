class Solution {
    private static int[] s = new int[100001];
    private static int a = 0;
    public int longestBalanced(int[] nums) {
        a++; 
        int n = nums.length, r = 0;
        for (int i = 0; i < n && n - i > r; i++) {
            int[] A = new int[2];
            int m = (a << 16) | (i + 1);
            for (int j = i; j < n; j++) {
                int v = nums[j];
                if (s[v] != m) {
                    s[v] = m;
                    A[v & 1]++;
                }
                if (A[0] == A[1]) r = Math.max(r, j - i + 1);
            }
        }

        return r;
    }
}
