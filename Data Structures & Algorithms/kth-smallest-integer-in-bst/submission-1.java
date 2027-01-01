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
        List<Integer> resultList = Arrays.asList(k, -1);
        traverse(root, resultList);
        return resultList.getLast();
    }

    private void traverse(TreeNode node, List<Integer> resultList) {
        if (node == null) {
            return;
        }

        traverse(node.left, resultList);
        resultList.set(0, resultList.getFirst()-1);

        if (resultList.getFirst() == 0) {
            resultList.set(1, node.val);
            return;
        }

        traverse(node.right, resultList);
    }
}
