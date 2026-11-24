package search;

public class ArrangeCoins {
    public long sqrt(long x) {
        if (x == 0) {
            return 0;
        }
        long lo = 1;
        long hi = x;

        while (lo <= hi) {
            long mid = lo + (hi - lo) / 2;
            if (mid == x / mid) {
                return mid;
            }
            else if (mid > x / mid) {
                hi = mid - 1;
            }
            else {
                lo = mid + 1;
            }
        }
        return hi;
    }
    public int arrangeCoins(int n) {
        long m = (long)n;
        return (int)((sqrt(8 * m + 1) - 1) / 2);
    }
}
