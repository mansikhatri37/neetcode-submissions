class Solution {
    List<List<Integer>> res;

    public void helper(int []nums, int idx, ArrayList<Integer> curr){

        //base condition
        if(idx == nums.length){
            res.add(new ArrayList<>(curr));
            return;
        }

        //take
        curr.add(nums[idx]);

        //recursion
        helper(nums, idx + 1, curr);

        //skip
        curr.remove(curr.size() - 1);

        // Skip duplicates
        while (idx + 1 < nums.length &&
               nums[idx] == nums[idx + 1]) {
            idx++;
        }

        //recursion
        helper(nums, idx + 1, curr);
    }

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        
        res = new ArrayList<>();
        Arrays.sort(nums);
        helper(nums, 0, new ArrayList<>());
        return res;
        
    }
}
