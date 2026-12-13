class Solution {
    List<List<Integer>> res;

    public List<List<Integer>> permute(int[] nums) {
        
        res = new ArrayList<>();
        helper(new ArrayList<>(), nums, new boolean[nums.length]);
        return res;
    }

    public void helper(List<Integer> curr, int[]nums,boolean[] pick){

        if(curr.size() == nums.length){
            res.add(new ArrayList<>(curr));
            return;
        }

        for(int i = 0 ; i < nums.length ; i++){
            if(!pick[i]){
                //eligible digit to be added to the current permutation
                curr.add(nums[i]);
                pick[i] = true;
                //recursion
                helper(curr, nums, pick);
                //backtrack
                curr.remove(curr.size()-1);
                //remove
                pick[i] = false;
            }
        }
    }
}
