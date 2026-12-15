class Solution {
    public int largestPalindrome(int n) {
        if (n == 1) {
            return 9;
        }

        long high = (long) Math.pow(10, n) - 1;
        long low = high / 10;

        for (long left = high; left > low; left--) {
            String leftStr = Long.toString(left);
            String palStr = leftStr + new StringBuilder(leftStr).reverse().toString();
            long palindrome = Long.parseLong(palStr);

            for (long f = high; f * f >= palindrome; f--) {
                if (palindrome % f == 0) {
                    long other = palindrome / f;
                    if (other <= high) {
                        return (int) (palindrome % 1337);
                    }
                }
            }
        }

        return -1;
    }
}