class Solution {
    public String getSmallestString(int n, int k) {
        char[] res = new char[n];
        // Start with all 'a's (each worth 1), leaving (k - n) to distribute.
        java.util.Arrays.fill(res, 'a');
        int remaining = k - n;

        for (int i = n - 1; i >= 0 && remaining > 0; i--) {
            int add = Math.min(25, remaining); // 'a' is already 1, so max extra is +25 ('z' = 26)
            res[i] += add;
            remaining -= add;
        }

        return new String(res);
    }
}