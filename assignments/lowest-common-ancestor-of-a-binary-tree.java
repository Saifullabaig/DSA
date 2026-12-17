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
 * Problem: Lowest Common Ancestor of a Binary Tree
 *          (https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/)
 * Approach: Post-order recursion that returns p or q if found in a subtree (null otherwise). If
 *           both the left and right calls return non-null, p and q are on different sides and the
 *           current node is the LCA; otherwise pass up whichever side found something.
 * Time: O(n)  Space: O(h) recursion
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null || root == p || root == q){
            return root;
        }
        TreeNode left = lowestCommonAncestor(root.left, p ,q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);
        if(left == null){
            return right;
        }
        else if(right == null){
            return left;
        }
        else {
            return root;
        }
    }
}
//https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/