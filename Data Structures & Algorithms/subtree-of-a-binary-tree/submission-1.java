class Solution {

    public boolean rootMatch(TreeNode root, TreeNode subRoot) {

        if (root == null) return false;

        if (isSame(root, subRoot)) return true;

        return rootMatch(root.left, subRoot) ||
               rootMatch(root.right, subRoot);
    }

    public boolean isSame(TreeNode p, TreeNode q) {

        if (p == null && q == null) return true;

        if (p == null || q == null) return false;

        if (p.val != q.val) return false;

        return isSame(p.left, q.left) &&
               isSame(p.right, q.right);
    }

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {

        if (subRoot == null) return true;

        if (root == null) return false;

        return rootMatch(root, subRoot);
    }
}