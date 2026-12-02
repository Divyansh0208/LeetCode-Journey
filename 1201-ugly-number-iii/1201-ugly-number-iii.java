class Solution {
    private long ab,ca,bc,abc;

    private long lcm(long a,long b){
        return a / gcd(a,b) *b;
    }
    private long gcd(long a,long b){
        while(b!= 0){
            long t = a % b;
            a = b;
            b = t;
        }
        return a;
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        ab = lcm(a,b);
        bc = lcm(b,c);
        ca = lcm(c,a);
        abc = lcm(ab,c);
        long l = 1, r = 2_000_000_000L, res = r;
        while(l<=r){
            long mid = l + (r-l)/2;
            if(countUgly(mid,a,b,c) >= n){
                res = mid;
                r = mid-1;
            }
            else l = mid+1;
        }
        return (int) res;
    }
    private long countUgly(long x , int a, int b, int c){
        long count = x/a + x/b + x/c;
        count -= x/ab;
        count -= x/bc;
        count -= x/ca;
        count += x/abc;
        return count;
    }
}