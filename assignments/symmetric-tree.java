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
 * Problem: Symmetric Tree (https://leetcode.com/problems/symmetric-tree/)
 * Approach: Compare the left and right subtrees as mirror images: two nodes match if both are null,
 *           or their values are equal and the outer pair (left.left, right.right) and inner pair
 *           (left.right, right.left) match recursively.
 * Time: O(n)  Space: O(h) recursion
 */
class Solution {
    public boolean isSymmetric(TreeNode root) {
        return solve(root.left, root.right);
    }
    boolean solve(TreeNode n1, TreeNode n2){
        if(n1==null || n2==null) return n1==n2;
        return (n1.val == n2.val) && solve(n1.left, n2.right) && solve(n1.right, n2.left);
    }
}
//https://leetcode.com/problems/symmetric-tree/