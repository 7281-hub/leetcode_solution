class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> result = new ArrayList<>();
        backtrack(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(
            int[] candidates,
            int remaining,
            int start,
            List<Integer> current,
            List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = start; i < candidates.length; i++) {
            // Skip duplicate candidates at the same decision depth
            if (i > start && candidates[i] == candidates[i - 1]) {
                continue;
            }

            // Prune branches where the current number exceeds the remaining target
            if (candidates[i] > remaining) {
                break;
            }

            current.add(candidates[i]);
            // Pass i + 1 because each candidate can be used at most once
            backtrack(candidates, remaining - candidates[i], i + 1, current, result);
            current.remove(current.size() - 1);
        }
    }
}