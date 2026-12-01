class Solution {
    private static final long LIMIT = 2_000_000_000L;

    public int nthUglyNumber(int n, int a, int b, int c) {
        long l = 1;
        long r = LIMIT;
        while (l < r) {
            long mid = l + (r - l) / 2;
            if (count(mid, a, b, c) >= n) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return (int) l;
    }

    private long count(long n, long a, long b, long c) {
        long x = lcm(a, b);
        long y = lcm(b, c);
        long z = lcm(a, c);
        long w = lcm(x, c);
        return n / a + n / b + n / c - n / x - n / y - n / z + n / w;
    }

    private long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    private long lcm(long x, long y) {
        long g = gcd(x, y);
        long q = x / g;
        if (q > LIMIT / y) return LIMIT + 1;
        return q * y;
    }
}