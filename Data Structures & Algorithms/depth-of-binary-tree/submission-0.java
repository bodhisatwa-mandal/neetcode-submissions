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
    int d = 0;
    public int maxDepth(TreeNode root) {
        helper(root, 1);
        return d;
    }
    private void helper(TreeNode root, int n) {
        if(root==null) {
            return;
        }
        if(d<n) {
            d=n;
        }
        helper(root.left, n+1);
        helper(root.right, n+1);
    }
}
