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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        int current = root.val;

        int min = Math.min(p.val, q.val);
        int max = Math.max(p.val, q.val);

        // Case 1: root value is between p.val and q. val, return root because p and q are on the left and right respectively
        if (min <= current && current <= max) {
            return root;
        }
        // Case 2: Both values sit on the left
        else if (max <= current) {
            return lowestCommonAncestor(root.left, p, q);
        } else {
            return lowestCommonAncestor(root.right, p, q);
        }
    }
}