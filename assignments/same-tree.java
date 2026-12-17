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
 * Problem: Same Tree (https://leetcode.com/problems/same-tree/)
 * Approach: Recursive comparison: two trees are the same if both are null, or both exist with equal
 *           values and their left and right subtrees are the same. Note: the class's closing brace
 *           is missing in this file.
 * Time: O(n)  Space: O(h) recursion
 */
class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if(p==null && q==null) return true;
        if(p== null || q== null) return false;
        if(p.val == q.val){
            return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
        }else{
            return false;
        }
    }

//https://leetcode.com/problems/same-tree/