class Solution {
    public double findMaxAverage(int[] nums, int k) {
       // 1. Compute the sum of the first window of size k
        long windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }

        // Seed maxSum with the initial window sum (handles all-negative arrays)
        long maxSum = windowSum;

        // 2. Slide the window one element at a time from index k to the end
        for (int i = k; i < nums.length; i++) {
            // Add the new incoming element and remove the oldest outgoing element
            windowSum += nums[i] - nums[i - k];

            // Update maxSum if the current window has a larger sum
            if (windowSum > maxSum) {
                maxSum = windowSum;
            }
        }

        // 3. Cast to double before dividing so decimal precision isn't truncated
        return (double) maxSum / k;
    }
}