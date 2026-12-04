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
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> travel = new LinkedList<>();
        postorderHelpder(root, travel);
        return travel;
    }

    private void postorderHelpder( TreeNode node, List<Integer> postorderTravel ) {
        if ( node == null ) {
            return;
        }
        postorderHelpder(node.left, postorderTravel);
        postorderHelpder(node.right, postorderTravel);
        postorderTravel.add(node.val);
    }
}