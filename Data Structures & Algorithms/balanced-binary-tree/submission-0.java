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
    boolean balanced;
    public boolean isBalanced(TreeNode root) {
        if(root==null) {
            return true;
        }
        balanced = true;
        int h = height(root);
        return balanced;
    }

    private int height(TreeNode node) {
        if(node == null) {
            return 0;
        }
        if(balanced==false) {
            return 0;
        }
        int leftHeight = height(node.left);
        int rightHeight = height(node.right);
        if(Math.abs(leftHeight-rightHeight)>1) {
            balanced=false;
            return 0;
        }
        return 1+Math.max(leftHeight, rightHeight);
    }
}
