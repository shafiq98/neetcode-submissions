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
    public int kthSmallest(TreeNode root, int k) {
        List<Integer> sortedValues = new ArrayList<>();
        traverse(root, sortedValues);
        return sortedValues.get(k - 1);
    }

    private void traverse(TreeNode root, List<Integer> sortedValues) {
        if (root == null) {
            return;
        }
        traverse(root.left, sortedValues);
        sortedValues.add(root.val);
        traverse(root.right, sortedValues);
    }
}
