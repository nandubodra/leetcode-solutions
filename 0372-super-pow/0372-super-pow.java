class Solution {
    int mod = 1337;

    public int superPow(int a, int[] b) {
        int res = 1;
        a %= mod;

        for (int digit : b) {
            res = (pow(res, 10) * pow(a, digit)) % mod;
        }

        return res;
    }

    private int pow(int a, int b) {
        int res = 1;
        a %= mod;

        while (b > 0) {
            if ((b & 1) == 1)
                res = (res * a) % mod;

            a = (a * a) % mod;
            b >>= 1;
        }

        return res;
    }
}