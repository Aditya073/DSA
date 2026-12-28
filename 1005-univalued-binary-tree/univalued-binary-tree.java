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
    boolean isUni = true;

    public boolean isUnivalTree(TreeNode root) {
        isUnivalTreeCheck(root);
        return isUni;
    }
    public void isUnivalTreeCheck(TreeNode root) {
        
        if(root == null) return;

        if(root.left != null && root.val != root.left.val){
            isUni = false;
            return;
        }

        if(root.right != null && root.val != root.right.val){
            isUni = false;
            return;
        }
        isUnivalTreeCheck(root.left);
        isUnivalTreeCheck(root.right);
    }
}