class Solution {
    List<List<Integer>> res;

    public void helper(List<Integer> curr, int idx, int[] candidates, int target) {

        if (target == 0) {
            res.add(new ArrayList<>(curr));
            return;
        }

        if (idx == candidates.length || target < 0) {
            return;
        }

        // Take
        curr.add(candidates[idx]);

        helper(curr, idx + 1, candidates,target - candidates[idx]);

        // Backtrack
        curr.remove(curr.size() - 1);

        // Not take: skip duplicates
        while (idx + 1 < candidates.length && candidates[idx] == candidates[idx + 1]) {
            idx++;
        }

        helper(curr, idx + 1, candidates, target);
    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        res = new ArrayList<>();

        helper(new ArrayList<>(), 0, candidates, target);

        return res;
    }
}