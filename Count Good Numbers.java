class Count Good Numbers {
    private static final long MOD = 1_000_000_007L;

    public int countGoodNumbers(long n) {
        long evenPositions = (n + 1) / 2;
        long oddPositions = n / 2;

        long evenWays = modPow(5L, evenPositions, MOD);
        long oddWays = modPow(4L, oddPositions, MOD);

        return (int) ((evenWays * oddWays) % MOD);
    }

    private long modPow(long base, long exp, long mod) {
        long result = 1L;
        base %= mod;

        while (exp > 0) {
            if ((exp & 1L) == 1L) {
                result = (result * base) % mod;
            }
            base = (base * base) % mod;
            exp >>= 1;
        }

        return result;
    }
}