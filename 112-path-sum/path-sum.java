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
    public boolean helper(TreeNode root,int targetSum,int sum){
        if(root==null) {
            // sum=0;
            return false;
        }
        if(root.left==null && root.right==null) {
            sum+=root.val;
            if(sum==targetSum) {
                // sum=0;
                return true;
            }else{
                // sum=0;
                return false; 
            }
            
        }
      
      return helper(root.left,targetSum,sum+=root.val) || helper(root.right,targetSum,sum);
      
    }
    public boolean hasPathSum(TreeNode root, int targetSum) {
        // return helper(root,targetSum,0);
        if(root==null) return false;
        if(root!=null && root.left==null && root.right==null){
            targetSum-=root.val;
            if(targetSum==0){
                 return true;
            }
            return false;
        }
        return hasPathSum(root.left,targetSum-=root.val) || hasPathSum(root.right,targetSum);
    }
}