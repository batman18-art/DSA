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
     public void printNthlevel(TreeNode root,int n,List<Integer> arr){
        if(root==null) return;
        if(n==1) {
            arr.add(root.val);
            return;
        }
        printNthlevel(root.left,n-1,arr);
        printNthlevel(root.right,n-1,arr);
    }
    public void printNthlevel1(TreeNode root,int n,List<Integer> arr){
        if(root==null) return;
        if(n==1) {
            arr.add(root.val);
            return;
        }
        printNthlevel1(root.right,n-1,arr);
        printNthlevel1(root.left,n-1,arr);
    }
     public  int heigth(TreeNode root){
        if(root==null || root.left==null && root.right==null) return 0;
        return 1+Math.max(heigth(root.left),heigth(root.right));
    }
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
         if(root==null) return ans;
        int level=heigth(root)+1;
        for(int i=1;i<=level;i++){
           List<Integer> arr=new ArrayList<>();
           if(i%2!=0){
              printNthlevel(root,i,arr);
           }else{
            printNthlevel1(root,i,arr);
           }
           ans.add(arr);
        }
        return ans;
    }
}