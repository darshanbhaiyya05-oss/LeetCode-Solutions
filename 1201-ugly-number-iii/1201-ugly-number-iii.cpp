class Solution {
public:
    long long gcd(long long a, long long b) {
        while (b != 0) {
            long long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    __int128 lcm(long long a, long long b) {
        return (__int128)(a / gcd(a, b)) * b;
    }

    int nthUglyNumber(int n, int a, int b, int c) {
        long long ab = lcm(a, b);
        long long ac = lcm(a, c);
        long long bc = lcm(b, c);
        __int128 abc = lcm(ab, c);

        long long low = 1;
        long long high = 1LL * n * min({a, b, c});

        while (low < high) {
            long long mid = low + (high - low) / 2;

            long long count = mid / a + mid / b + mid / c
                            - mid / ab - mid / ac - mid / bc
                            + (long long)((__int128)mid / abc);

            if (count >= n)
                high = mid;
            else
                low = mid + 1;
        }

        return (int)low;
    }
};