class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] cnt = new int[n + 1];
        int pMin = Integer.MAX_VALUE;
        for (int[] it : items) {
            cnt[it[0]]++;
            if (it[1] < pMin) pMin = it[1];
        }
        int[] mult = new int[n + 1];
        for (int f = 1; f <= n; f++) {
            if (cnt[f] == 0) continue;
            int s = 0;
            for (int m = f; m <= n; m += f) s += cnt[m];
            mult[f] = s;
        }
        long limit = 2L * pMin;
        long[] keys = new long[n];
        int k = 0;
        for (int[] it : items) {
            int d = mult[it[0]] - 1;
            if (d > 0 && it[1] < limit) keys[k++] = ((long) it[1] << 17) | d;   // d < 2^17
        }
        Arrays.sort(keys, 0, k); 
        long rem = budget, t = 0, best = rem / pMin;
        for (int i = 0; i < k; i++) {
            long q = keys[i] >>> 17, d = keys[i] & 0x1FFFF;
            if (q > rem) break;
            long take = Math.min(d, rem / q);
            t += take;
            rem -= take * q;
            long v = 2 * t + rem / pMin;
            if (v > best) best = v;
            if (take < d) break;
        }
        return (int) best;
    }
}