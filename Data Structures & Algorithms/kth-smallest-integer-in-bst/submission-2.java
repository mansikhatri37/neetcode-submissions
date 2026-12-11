class Solution {
    int res;
    int count;

    public void inorder(TreeNode root) {

        if (root == null) return;

        inorder(root.left);

        count++;

        if (count == k) {
            res = root.val;
            return;
        }

        inorder(root.right);
    }

    int k;

    public int kthSmallest(TreeNode root, int k) {
        this.k = k;
        count = 0;

        inorder(root);

        return res;
    }
}