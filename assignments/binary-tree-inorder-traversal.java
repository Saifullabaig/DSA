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
 * Problem: Binary Tree Inorder Traversal
 *          (https://leetcode.com/problems/binary-tree-inorder-traversal/)
 * Approach: Iterative inorder with an explicit stack: go left as far as possible pushing nodes;
 *           when stuck, pop a node, record it and continue with its right subtree. Stop when there
 *           is no current node and the stack is empty.
 * Time: O(n)  Space: O(h)
 */
class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        Stack<TreeNode> s = new Stack<>();
        TreeNode node = root;
        while(true){
            if(node != null){
                s.push(node);
                node = node.left;
            }
            else{
                if(s.isEmpty()){
                    break;
                }else{
                    node = s.pop();
                    res.add(node.val);
                    node = node.right;
                }
            }
        }
        return res;
    }
}
//https://leetcode.com/problems/binary-tree-inorder-traversal/