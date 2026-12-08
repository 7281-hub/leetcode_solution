class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int left = 0;
        long sum = 0;
        int minLen = Integer.MAX_VALUE;

        for (int right = 0; right < nums.length; right++) {
            // 1. Expand window to the right
            sum += nums[right];

            // 2. Shrink window from the left as much as possible while condition holds
            while (sum >= target) {
                minLen = Math.min(minLen, right - left + 1);
                sum -= nums[left];
                left++;
            }
        }

        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }
}