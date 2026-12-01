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
    public List<Integer> preorderTraversal(TreeNode root) {
      ArrayList<Integer> list = new ArrayList<>();
      helper(root,list);
      return list;

    }
     public void helper(TreeNode root, List<Integer> list) {

        // Base condition
        if (root == null) {
            return;
        }

        // Root
        list.add(root.val);

        // Left
        helper(root.left, list);

        // Right
        helper(root.right, list);
    }
}