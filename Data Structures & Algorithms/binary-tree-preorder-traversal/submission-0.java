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
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> preorderTraversalList = new LinkedList<>();
        treeHelper(root, preorderTraversalList);
        return preorderTraversalList;
    }

    private void treeHelper(TreeNode treeRoot, List<Integer> traverse ) {
        if ( treeRoot == null ) {
            return;
        }
        traverse.add(treeRoot.val);
        treeHelper(treeRoot.left, traverse);
        treeHelper(treeRoot.right, traverse);
    }
}