/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

/**
 * Problem: Lowest Common Ancestor of a Binary Search Tree
 *          (https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/)
 * Approach: Use BST ordering: if both p and q are greater than the current node go right, if both
 *           are smaller go left; otherwise they split here (or one equals the node), so the current
 *           node is the LCA.
 * Time: O(h)  Space: O(h) recursion
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null) return null;
        int curr = root.val;
        if(curr<p.val && curr<q.val){
            return lowestCommonAncestor(root.right, p, q);
        }
        if(curr>p.val && curr>q.val){
            return lowestCommonAncestor(root.left, p, q);
        }
        return root;
    }
}
//https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/