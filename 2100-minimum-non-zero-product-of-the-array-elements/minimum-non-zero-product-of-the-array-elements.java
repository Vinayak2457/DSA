
class Solution {
    static final long mod = 1000000007;

    public int minNonZeroProduct(int p) {

        long max = (modPow(2, p) - 1 + mod) % mod;
        long base = (modPow(2, p) - 2 + mod) % mod;

        long exp = (1L << (p - 1)) - 1;

        return (int)(max * modPow(base, exp) % mod);
    }

    public long modPow(long base, long exp) {
        if (exp == 0) return 1;

        long half = modPow(base, exp / 2);

        long ans = (half * half) % mod;

        if (exp % 2 != 0) {
            ans = (ans * base) % mod;
        }

        return ans;
    }
}


