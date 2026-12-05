class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
          long ab = lcm(a,b), bc = lcm(b,c);
        long ac = lcm(a,c), abc = lcm(ab,c);

        long l = 1, r = 2000000000L;

        while (l < r) {
            long m = l + (r-l)/2;

            long count = m/a + m/b + m/c
                       - m/ab - m/bc - m/ac + m/abc;

            if (count < n) l = m+1;
            else r = m;
        }
        return (int)l;
    }

    long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a%b);
    }

    long lcm(long a, long b) {
        return a/gcd(a,b)*b;
    }
}