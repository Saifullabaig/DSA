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
 * Problem: Binary Tree Level Order Traversal II
 *          (https://leetcode.com/problems/binary-tree-level-order-traversal-ii/)
 * Approach: Ordinary level-order BFS, but each finished level is inserted at the front of the
 *           result so the levels come out bottom-up.
 * Time: O(n + L^2) worst case, since add(0, ...) on an ArrayList shifts the L levels already stored
 *       (effectively O(n) for typical trees)  Space: O(n)
 */
class Solution {
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> res =new ArrayList<>();
        if(root == null ) return res;
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            int n = q.size();
            List<Integer> temp = new ArrayList<>();
            for(int i=0;i<n;i++){
                TreeNode node = q.poll();
                if(node.left != null){
                    q.add(node.left);
                }
                if(node.right != null){
                    q.add(node.right);
                }
                temp.add(node.val);
            }
            res.add(0, temp);
        }
        return res;
    }
}
//https://leetcode.com/problems/binary-tree-level-order-traversal-ii/