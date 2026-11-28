class Solution {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            // Found target directly at mid
            if (nums[mid] == target) {
                return mid;
            }

            // Check if the left half [left ... mid] is strictly sorted.
            // Using '<=' handles the 2-element boundary case where left == mid.
            if (nums[left] <= nums[mid]) {
                // Target lies inside the sorted left half
                if (nums[left] <= target && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    // Target must be in the right half
                    left = mid + 1;
                }
            } 
            // Otherwise, the right half [mid ... right] is guaranteed to be sorted.
            else {
                // Target lies inside the sorted right half
                if (nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    // Target must be in the left half
                    right = mid - 1;
                }
            }
        }

        // Target does not exist in the array
        return -1;
    }
}