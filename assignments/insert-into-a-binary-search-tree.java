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
 * Problem: Insert into a Binary Search Tree
 *          (https://leetcode.com/problems/insert-into-a-binary-search-tree/)
 * Approach: Iteratively walk down from the root, going right when val >= the node's value and left
 *           otherwise, and attach a new node at the first empty spot.
 * Time: O(h)  Space: O(1)
 */
class Solution {
    public TreeNode insertIntoBST(TreeNode root, int val) {
        if(root == null) return new TreeNode(val);
        TreeNode curr = root;
        while(true){
            if(curr.val <= val){
                if(curr.right != null){
                    curr = curr.right;
                }else{
                    curr.right = new TreeNode(val);
                    break;
                }
            }else{
                if(curr.left != null){
                    curr = curr.left;
                }else{
                    curr.left = new TreeNode(val);
                    break;
                }
            }
        }
        return root;
    }
}
//https://leetcode.com/problems/insert-into-a-binary-search-tree/