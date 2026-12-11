/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public void inorder(TreeNode root, List<Integer> inorder){

        if(root == null) return;

        inorder(root.left, inorder);
        inorder.add(root.val);
        inorder(root.right, inorder);
    }
    public boolean isValidBST(TreeNode root) {

        List<Integer> inorder = new ArrayList<>();
        inorder(root, inorder);

        for(int i = 1  ; i < inorder.size() ; i++){

            if(inorder.get(i) <= inorder.get(i-1)){
                return false;
            }
        }

        return true;
    }
}
