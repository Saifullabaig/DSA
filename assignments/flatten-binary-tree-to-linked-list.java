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
 * Problem: Flatten Binary Tree to Linked List
 *          (https://leetcode.com/problems/flatten-binary-tree-to-linked-list/)
 * Approach: Iterative preorder with a stack: push the right child, then the left child, so the left
 *           is popped next. Each popped node's right pointer is set to the next node in preorder
 *           (the stack top) and its left pointer is cleared.
 * Time: O(n)  Space: O(h)
 */
class Solution {
    public void flatten(TreeNode root) {
        if(root == null){
            return;
        }
        Stack<TreeNode> st = new Stack<>();
        st.push(root);
        while(!st.isEmpty()){
            TreeNode curr = st.pop();
            if(curr.right!=null){
                st.push(curr.right);
            }
            if(curr.left!=null){
                st.push(curr.left);
            }
            if(!st.isEmpty()){
                curr.right = st.peek();
            }
            curr.left = null;
        }
    }
}
//https://leetcode.com/problems/flatten-binary-tree-to-linked-list/