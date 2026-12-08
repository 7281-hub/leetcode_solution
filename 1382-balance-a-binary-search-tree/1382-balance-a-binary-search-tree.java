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
    public TreeNode balanceBST(TreeNode root) {
        List<TreeNode> sortedNodes = new ArrayList<>();
        inorder(root, sortedNodes);
        return buildBalancedBST(sortedNodes, 0, sortedNodes.size() - 1);
    }

    private void inorder(TreeNode node, List<TreeNode> sortedNodes) {
        if (node == null) {
            return;
        }
        inorder(node.left, sortedNodes);
        sortedNodes.add(node);
        inorder(node.right, sortedNodes);
    }

    private TreeNode buildBalancedBST(List<TreeNode> nodes, int left, int right) {
        if (left > right) {
            return null;
        }

        int mid = left + (right - left) / 2;
        TreeNode root = nodes.get(mid);

        // Clear old pointers so no accidental cycles or stale links remain
        root.left = buildBalancedBST(nodes, left, mid - 1);
        root.right = buildBalancedBST(nodes, mid + 1, right);

        return root;
    }
}