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

    TreeNode dummy = new TreeNode(0);
    TreeNode curr = dummy;

    public TreeNode increasingBST(TreeNode root) {
        inorder(root);
        return dummy.right;
    }

    void inorder(TreeNode root) {

        if (root == null) {
            return;
        }

        // 1. Left
        inorder(root.left);

        // 2. Current node
        curr.right = root;
        curr = curr.right;

        // old left hata do
        root.left = null;

        // 3. Right
        inorder(root.right);
    }
}