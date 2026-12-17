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
 * Problem: Root Equals Sum of Children (https://leetcode.com/problems/root-equals-sum-of-children/)
 * Approach: The tree always has exactly a root and two children, so compare root.val with left.val
 *           + right.val directly.
 * Time: O(1)  Space: O(1)
 */
class Solution {
    public boolean checkTree(TreeNode root) {
        return root.val == root.left.val + root.right.val;
    }
}
//https://leetcode.com/problems/root-equals-sum-of-children/