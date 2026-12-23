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

    private int preIndex = 0;

    private Map<Integer, Integer> map = new HashMap<>();

    public TreeNode buildTree(int[] preorder, int[] inorder) {

        // store inorder indices
        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }

        return build(preorder, 0, inorder.length - 1);
    }

    private TreeNode build(int[] preorder,
                           int left,
                           int right) {

        // no nodes left
        if (left > right) {
            return null;
        }

        // current root from preorder
        int rootValue = preorder[preIndex++];

        TreeNode root = new TreeNode(rootValue);

        // root position in inorder
        int mid = map.get(rootValue);

        // build left subtree
        root.left = build(preorder, left, mid - 1);

        // build right subtree
        root.right = build(preorder, mid + 1, right);

        return root;
    }
}