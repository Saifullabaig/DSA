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
 * Problem: Lowest Common Ancestor of Deepest Leaves
 *          (https://leetcode.com/problems/lowest-common-ancestor-of-deepest-leaves/)
 * Approach: Compare the heights of the left and right subtrees: if equal, the deepest leaves are on
 *           both sides and the current node is their LCA; otherwise recurse into the deeper side.
 *           Heights are recomputed at each level.
 * Time: O(n log n) for balanced trees, O(n^2) worst case  Space: O(h) recursion
 */
class Solution {
    public TreeNode lcaDeepestLeaves(TreeNode root) {
        if(root==null) return null;
        int lh = height(root.left);
        int rh = height(root.right);
        if(lh==rh) return root;
        else if(lh>rh) return lcaDeepestLeaves(root.left);
        else return lcaDeepestLeaves(root.right);
    }
    private int height(TreeNode root){
        if(root == null) return 0;
        return (int) Math.max(height(root.left), height(root.right))+1;
    }
}
//https://leetcode.com/problems/lowest-common-ancestor-of-deepest-leaves/