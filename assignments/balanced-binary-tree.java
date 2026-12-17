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
 * Problem: Balanced Binary Tree (https://leetcode.com/problems/balanced-binary-tree/)
 * Approach: Bottom-up DFS that returns a subtree's height, or -1 as soon as any subtree is
 *           unbalanced (height difference > 1). The -1 propagates up, so each node is visited once.
 * Time: O(n)  Space: O(h) recursion
 */
class Solution {
    public boolean isBalanced(TreeNode root) {
        if(root == null) return true;
        if(findHeight(root) == -1) return false;
        return true;
    }
    int findHeight(TreeNode root){
        if(root == null){
            return 0;
        }
        int lh = findHeight(root.left);
        int rh = findHeight(root.right);
        if(lh == -1 || rh == -1) return -1;
        if(Math.abs(rh - lh) > 1) return -1;
        return Math.max(lh, rh) + 1;
    }
}
//https://leetcode.com/problems/balanced-binary-tree/