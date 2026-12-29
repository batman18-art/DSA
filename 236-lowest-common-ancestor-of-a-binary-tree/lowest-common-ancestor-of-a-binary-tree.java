class Solution {
    private boolean contains(TreeNode root, TreeNode node) {
        if (root == null) return false;
        if (root == node) return true;
        return contains(root.left, node) || contains(root.right, node);
    }

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) {
            return root;
        }

        boolean pInLeft = contains(root.left, p);
        boolean qInLeft = contains(root.left, q);

        // If p and q are on opposite sides of root, root is the LCA
        if (pInLeft != qInLeft) {
            return root;
        }

        // Both are in the same subtree
        return pInLeft
            ? lowestCommonAncestor(root.left, p, q)
            : lowestCommonAncestor(root.right, p, q);
    }
}
