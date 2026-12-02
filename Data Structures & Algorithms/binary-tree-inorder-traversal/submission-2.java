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

    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> inorderList = new LinkedList<>();
        inorderTraversalHelper(root, inorderList);
        return inorderList;
    }

    private void inorderTraversalHelper(TreeNode rootHelper, List<Integer> result ) {
        if ( rootHelper == null ) {
            return;
        }
        inorderTraversalHelper(rootHelper.left, result);
        result.add(rootHelper.val);
        inorderTraversalHelper(rootHelper.right, result);
    }
}