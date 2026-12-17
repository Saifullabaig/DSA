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
/**
 * Problem: Binary Tree Maximum Path Sum
 *          (https://leetcode.com/problems/binary-tree-maximum-path-sum/)
 * Approach: Post-order DFS where maxDownPath returns the best path sum going down from a node
 *           through at most one child. Negative child gains are clamped to 0 (better to not
 *           extend). At each node, left gain + right gain + node value is a path that bends there;
 *           the best of these is the answer.
 * Time: O(n)  Space: O(h) recursion
 */
class Solution {
    int maxi = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        maxDownPath(root);
        return maxi;
    }

    private int maxDownPath(TreeNode root){
        if(root == null){
            return 0;
        }
        int lh = Math.max(0, maxDownPath(root.left));
        int rh = Math.max(0, maxDownPath(root.right));
        // Path that turns at this node: may use both children
        maxi = Math.max(maxi, lh+rh+root.val);
        // Parent can only continue through one side
        return Math.max(lh, rh) + root.val;
    }
}
//https://leetcode.com/problems/binary-tree-maximum-path-sum/