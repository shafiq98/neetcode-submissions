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
    public int diameterOfBinaryTree(TreeNode root) {
        int[] best = new int[]{0};
        diameterOfBinaryTreeRecursive(root, best);
        return best[0];
    }

    private int diameterOfBinaryTreeRecursive(TreeNode root, int[] best) {
        if (root == null) {
            return 0;
        }

        int left = diameterOfBinaryTreeRecursive(root.left, best);
        int right = diameterOfBinaryTreeRecursive(root.right, best);
        best[0] = Math.max(best[0], left+right);
        return Math.max(left, right) + 1;
    }
}
