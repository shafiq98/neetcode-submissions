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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        rightSideView(root, result, 0);
        return result;
    }

    public void rightSideView(TreeNode root, List<Integer> result, Integer depth) {
        if (root == null) {
            return;
        }

        // depth 0, size 0 means we haven't added anything yet
        if (result.size() == depth) {
            result.add(root.val);
        } else {
            // depth n, size n+1 means we've added an element at that depth, but we need to replace it since it will be the new right-most value
            result.set(depth, root.val);
        }

        rightSideView(root.left, result, depth + 1);
        rightSideView(root.right, result, depth + 1);
    }
}
