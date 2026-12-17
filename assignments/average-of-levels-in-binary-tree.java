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
 * Problem: Average of Levels in Binary Tree
 *          (https://leetcode.com/problems/average-of-levels-in-binary-tree/)
 * Approach: Level-order BFS: process the queue one level at a time (its size at the start of the
 *           level), sum the values in a double and divide by the level size.
 * Time: O(n)  Space: O(w) for the widest level
 */
class Solution {
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> res = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            double n = q.size();
            double row = 0;
            for(int i=0;i<n;i++){
                TreeNode node = q.poll();
                row+=node.val;
                if(node.left != null) q.add(node.left);
                if(node.right != null) q.add(node.right);
            }
            res.add(row/n);
        }
        return res;
    }
}
//https://leetcode.com/problems/average-of-levels-in-binary-tree/