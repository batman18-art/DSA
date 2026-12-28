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
    public int height(TreeNode root){
        if(root==null || root.left==null && root.right==null){
            return 0;
        }
        return 1+Math.max(height(root.left),height(root.right));
    }
    public boolean isBalanced(TreeNode root) {
        if(root==null) return true;
        int lefth=height(root.left);
        if(root.left!=null) lefth++;
        int righth=height(root.right);
        if(root.right!=null) righth++;
        int d = Math.abs(lefth-righth);
        if(d>1) return false;
        return (isBalanced(root.left) && isBalanced(root.right));
    }
}