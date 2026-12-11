class Solution {
    public int goodNodes(TreeNode root) {
        return helper(root, Integer.MIN_VALUE);
    }

    public int helper(TreeNode root, int maxSoFar) {

        if(root == null) return 0;

        int res = (root.val >= maxSoFar) ? 1 : 0;
        maxSoFar = Math.max(maxSoFar, root.val);

        res += helper(root.left, maxSoFar);
        res += helper(root.right, maxSoFar);

        return res;
    }
}