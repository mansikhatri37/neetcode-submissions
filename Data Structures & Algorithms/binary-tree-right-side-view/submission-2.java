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
    public List<Integer> rightSideView(TreeNode root) {
        
        Queue<TreeNode> q = new LinkedList<>();

        List<List<Integer>> res = new ArrayList<>();

        q.add(root);

        while(!q.isEmpty()){

            List<Integer> level = new ArrayList<>();

            for(int i = q.size(); i >0 ; i--){

                TreeNode curr = q.poll();

                if(curr != null){
                    q.add(curr.left);
                    q.add(curr.right);
                    level.add(curr.val);
                }
            }

            if(level.size() != 0){
                res.add(level);
            }
        }

        ArrayList<Integer> rightSide = new ArrayList<>();

        for(List<Integer> level : res){

            int size = level.size();
            rightSide.add(level.get(size-1));
        }

        return rightSide;
    }
}
