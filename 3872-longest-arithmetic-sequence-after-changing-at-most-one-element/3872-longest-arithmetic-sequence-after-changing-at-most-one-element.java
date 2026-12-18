class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 3) return n;

        int m = n - 1;
        int[] D = new int[m];
        for (int i = 0; i < m; i++) {
            D[i] = nums[i + 1] - nums[i];
        }

        int[] leftLen = new int[m];
        leftLen[0] = 1;
        for (int i = 1; i < m; i++) {
            leftLen[i] = (D[i] == D[i - 1]) ? leftLen[i - 1] + 1 : 1;
        }

        int[] rightLen = new int[m];
        rightLen[m - 1] = 1;
        for (int i = m - 2; i >= 0; i--) {
            rightLen[i] = (D[i] == D[i + 1]) ? rightLen[i + 1] + 1 : 1;
        }

        int maxDLen = 0;
        
        for (int i = 0; i < m; i++) {
            if (leftLen[i] == m) {
                maxDLen = Math.max(maxDLen, leftLen[i]);
            } else {
                maxDLen = Math.max(maxDLen, leftLen[i] + 1);
            }
        }

        for (int i = 0; i < m - 1; i++) {
            int sum = D[i] + D[i + 1];
            if (sum % 2 == 0) {
                int d = sum / 2;
                int l1 = (i > 0 && D[i - 1] == d) ? leftLen[i - 1] : 0;
                int l2 = (i + 2 < m && D[i + 2] == d) ? rightLen[i + 2] : 0;
                maxDLen = Math.max(maxDLen, l1 + 2 + l2);
            }
        }

        return maxDLen + 1;
    }
}