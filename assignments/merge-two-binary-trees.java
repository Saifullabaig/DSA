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
 * Problem: Merge Two Binary Trees (https://leetcode.com/problems/merge-two-binary-trees/)
 * Approach: Recursive merge into root1: if one node is null use the other subtree as is; otherwise
 *           add root2's value to root1 and merge the children.
 * Time: O(min(n1, n2))  Space: O(h) recursion
 */
class Solution {
    public TreeNode mergeTrees(TreeNode root1, TreeNode root2) {
        if(root1 == null) return root2;
        if(root2 == null) return root1;
        root1.val += root2.val;
        root1.left = mergeTrees(root1.left, root2.left);
        root1.right = mergeTrees(root1.right, root2.right);
        return root1;
    }
}
//https://leetcode.com/problems/merge-two-binary-trees/