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
    int max_ht = 0;
    List<Integer> result;
    public List<Integer> rightSideView(TreeNode root) {
        result = new ArrayList<>();
        helper(root, 1);
        return result;
    }
    private void helper(TreeNode root, int height) {
        if(root==null) {
            return;
        }
        if(height>max_ht) {
            result.add(root.val);
            max_ht++;
        }
        helper(root.right, height+1);
        helper(root.left, height+1);
    }
}
