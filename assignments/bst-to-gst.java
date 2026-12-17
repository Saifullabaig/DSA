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
 * Problem: Binary Search Tree to Greater Sum Tree
 *          (https://leetcode.com/problems/binary-search-tree-to-greater-sum-tree/)
 * Approach: Reverse inorder traversal (right, node, left) visits values from largest to smallest.
 *           Keep a running sum and overwrite each node with it, so each node ends up holding the
 *           sum of all values >= it.
 * Time: O(n)  Space: O(h) recursion
 */
class Solution {
    private int sum = 0;
    public TreeNode bstToGst(TreeNode root) {
        if(root == null){
            return null;
        }
        bstToGst(root.right);
        sum+=root.val;
        root.val = sum;
        bstToGst(root.left);
        return root;
    }
}
//https://leetcode.com/problems/binary-search-tree-to-greater-sum-tree/