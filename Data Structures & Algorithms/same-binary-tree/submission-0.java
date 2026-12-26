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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        Stack<TreeNode[]> stack = new Stack<>();
        stack.push(new TreeNode[]{p, q});

        while (!stack.isEmpty()) {
            TreeNode[] current = stack.pop();

            TreeNode currentA = current[0];
            TreeNode currentB = current[1];

            if (currentA == null && currentB == null) continue;
            if (currentA != null && currentB != null && currentA.val == currentB.val) {
                stack.push(new TreeNode[]{currentA.left, currentB.left});
                stack.push(new TreeNode[]{currentA.right, currentB.right});
            } else {
                return false;
            }
        }

        return true;
    }
}
