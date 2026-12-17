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
 * Problem: Count Complete Tree Nodes (https://leetcode.com/problems/count-complete-tree-nodes/)
 * Approach: Plain recursive count: nodes(root) = nodes(left) + nodes(right) + 1. This does not use
 *           the "complete" property; comparing leftmost and rightmost heights would give O(log^2
 *           n).
 * Time: O(n)  Space: O(h) recursion
 */
class Solution {
    public int countNodes(TreeNode root) {
        return count(root);
    }
    int count(TreeNode root){
        if(root == null){
            return 0;
        }
        int l = count(root.left);
        int r = count(root.right);
        return l+r+1;
    }
}
//https://leetcode.com/problems/count-complete-tree-nodes/