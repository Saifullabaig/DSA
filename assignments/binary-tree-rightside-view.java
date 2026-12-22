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
 * Problem: Binary Tree Right Side View (https://leetcode.com/problems/binary-tree-right-side-view/)
 * Approach: DFS that visits the right child before the left one while tracking depth. The first
 *           node reached at each depth is the rightmost one, recorded when res.size() == level.
 * Time: O(n)  Space: O(h) recursion
 */
class Solution {
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        find(root, 0, res);
        return res;
    }
    void find(TreeNode root, int level, List<Integer> res){
        if(root == null){
            return;
        }
        if(res.size() == level){
            res.add(root.val);
        }
        find(root.right, level+1, res);
        find(root.left, level+1, res);
    }
}
//https://leetcode.com/problems/binary-tree-right-side-view/