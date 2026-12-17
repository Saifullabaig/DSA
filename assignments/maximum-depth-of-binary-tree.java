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
 * Problem: Maximum Depth of Binary Tree
 *          (https://leetcode.com/problems/maximum-depth-of-binary-tree/)
 * Approach: Recursive DFS: depth(node) = 1 + max(depth(left), depth(right)), with 0 for null.
 * Time: O(n)  Space: O(h) recursion
 */
class Solution {
    public int maxDepth(TreeNode root) {
        if(root == null) return 0;
        if(root.left == null && root.right == null) return 1;
        int max = Math.max(maxDepth(root.left), maxDepth(root.right));
        return max+1;
    }
}
//https://leetcode.com/problems/maximum-depth-of-binary-tree/