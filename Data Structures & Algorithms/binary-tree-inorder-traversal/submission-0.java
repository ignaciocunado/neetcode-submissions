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
    public List<Integer> inorderTraversal(TreeNode root) {
        return helper(root, new ArrayList<>());
    }

    private List<Integer> helper(TreeNode root, List<Integer> nodes) {
        if(root == null) {
            return nodes;
        }
        
        if(root.left != null) {
            helper(root.left, nodes);
        }

        nodes.add(root.val);

        if(root.right != null) {
            helper(root.right, nodes);
        }

        return nodes;
    }
}