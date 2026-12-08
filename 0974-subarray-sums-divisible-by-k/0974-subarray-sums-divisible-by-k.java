class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int[] remCount = new int[k];
        remCount[0] = 1; // Empty prefix has remainder 0

        int prefixSum = 0;
        int count = 0;

        for (int num : nums) {
            prefixSum += num;
            int rem = prefixSum % k;

            // Normalize negative remainders into [0, k - 1]
            if (rem < 0) {
                rem += k;
            }

            count += remCount[rem];
            remCount[rem]++;
        }

        return count;
    }
}