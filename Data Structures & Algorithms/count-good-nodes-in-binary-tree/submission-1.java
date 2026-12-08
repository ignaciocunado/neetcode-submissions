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
        if(root == null) {
            return 0;
        }

        return 1 + recursion(root.left, root.val) + recursion(root.right, root.val);
    }

    private int recursion(TreeNode root, int maxSoFar) {
        if(root == null) {
            return 0;
        }

        maxSoFar = Math.max(maxSoFar, root.val);
        int sum = (root.val >= maxSoFar) ? 1 : 0;

        return sum + recursion(root.left, maxSoFar) + recursion(root.right, maxSoFar);
    }
}
