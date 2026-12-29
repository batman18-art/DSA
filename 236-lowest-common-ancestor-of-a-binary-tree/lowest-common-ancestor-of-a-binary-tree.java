class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) {
            return root;
        }

        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        // p and q were found in different subtrees -> current node is the LCA
        if (left != null && right != null) {
            return root;
        }

        // Otherwise propagate whichever side found a match (or null)
        return (left != null) ? left : right;
    }
}