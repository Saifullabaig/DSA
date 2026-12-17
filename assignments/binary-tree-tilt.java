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
 * Problem: Binary Tree Tilt (https://leetcode.com/problems/binary-tree-tilt/)
 * Approach: Post-order DFS returns each subtree's sum; at every node the tilt |leftSum - rightSum|
 *           is added to a running total.
 * Time: O(n)  Space: O(h) recursion
 */
class Solution {
    int sum;
    public int findTilt(TreeNode root) {
        if(root == null) return 0;
        dfs(root);
        return sum;
    }
    private int dfs(TreeNode root){
        if(root==null){
            return 0;
        }
        int leftSum = dfs(root.left);
        int rightSum = dfs(root.right);
        sum+=Math.abs(leftSum-rightSum);
        return leftSum+rightSum+root.val;
    }
}
//https://leetcode.com/problems/binary-tree-tilt/