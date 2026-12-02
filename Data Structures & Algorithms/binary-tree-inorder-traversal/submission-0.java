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

    List<Integer> inorderList = new LinkedList<>();

    public List<Integer> inorderTraversal(TreeNode root) {
        inorderTraversalHelper(root);
        return inorderList;
    }

    private void inorderTraversalHelper(TreeNode rootHelper) {
        if ( rootHelper == null ) {
            return;
        }
        inorderTraversalHelper(rootHelper.left);
        inorderList.add(rootHelper.val);
        inorderTraversalHelper(rootHelper.right);
    }
}