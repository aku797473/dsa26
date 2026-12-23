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

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (root == null) return false;

        // If trees match, return true
        if (isSame(root, subRoot)) return true;

        // Otherwise check left and right subtree
        return isSubtree(root.left, subRoot) || 
               isSubtree(root.right, subRoot);
    }

    // Check if two trees are identical
    public boolean isSame(TreeNode s, TreeNode t) {
        if (s == null && t == null) return true;
        if (s == null || t == null) return false;
        if (s.val != t.val) return false;

        return isSame(s.left, t.left) && 
               isSame(s.right, t.right);
    }
}
