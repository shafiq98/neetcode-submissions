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
    public int goodNodes(TreeNode root) {
        List<Integer> result = Arrays.asList(0);
        goodNodes(root, result, root.val);
        return result.getFirst();
    }

    private void goodNodes(TreeNode root, List<Integer> result, Integer max) {
        if (root == null) {
            return;
        }
        if (root.val >= max) {
            // The maximum we've found so far on this path, is less than the current value, meaning its all smaller
            result.set(0, result.getFirst()+1);
        }
        max = Math.max(root.val, max);
        goodNodes(root.left, result, max);
        goodNodes(root.right, result, max);
    }
}
