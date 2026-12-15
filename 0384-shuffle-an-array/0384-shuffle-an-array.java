class Solution {
    private final int[] original;
    private int[] current;
    private final Random rand;

    public Solution(int[] nums) {
        this.original = nums.clone();
        this.current = nums.clone();
        this.rand = new Random();
    }

    public int[] reset() {
        current = original.clone();
        return current;
    }

    public int[] shuffle() {
        int n = current.length;
        for (int i = 0; i < n; i++) {
            int j = i + rand.nextInt(n - i);
            int temp = current[i];
            current[i] = current[j];
            current[j] = temp;
        }
        return current;
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(nums);
 * int[] param_1 = obj.reset();
 * int[] param_2 = obj.shuffle();
 */