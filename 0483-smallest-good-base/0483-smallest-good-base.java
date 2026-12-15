class Solution {
    public String smallestGoodBase(String n) {
        long num = Long.parseLong(n);
        int maxM = (int) (Math.log(num + 1) / Math.log(2));

        for (int m = maxM; m >= 2; m--) {
            long left = 2;
            long right = num - 1;

            while (left <= right) {
                long mid = left + (right - left) / 2;
                int cmp = compareGeometricSum(mid, m, num);

                if (cmp == 0) {
                    return Long.toString(mid);
                } else if (cmp < 0) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }

        return Long.toString(num - 1);
    }

    // Returns -1 if sum < target, 0 if sum == target, 1 if sum > target
    private int compareGeometricSum(long k, int m, long target) {
        long sum = 1;
        long cur = 1;

        for (int i = 1; i < m; i++) {
            if (cur > (target - sum) / k) {
                return 1;
            }
            cur *= k;
            sum += cur;
        }

        if (sum < target) return -1;
        if (sum > target) return 1;
        return 0;
    }
}