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
    public TreeNode helper(int[] pre,int pl,int ph,int[] in,int il,int ih){
       if(pl>ph) return null;
       TreeNode root=new TreeNode(pre[pl]);
       int i=0;
       while(in[i]!=pre[pl]) i++;
       int leftSize=i-il;
       root.left=helper(pre,pl+1,pl+leftSize,in,il,i-1);
       root.right=helper(pre,pl+leftSize+1,ph,in,i+1,ih);
       return root;
    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int n=inorder.length;
        return helper(preorder,0,n-1,inorder,0,n-1);
    }
}