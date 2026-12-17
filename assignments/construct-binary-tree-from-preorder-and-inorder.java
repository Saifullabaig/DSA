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
 * Problem: Construct Binary Tree from Preorder and Inorder Traversal
 *          (https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/)
 * Approach: The first preorder element is the root; its position in inorder (looked up in a value
 *           -> index map) splits the left and right subtrees. With numsLeft nodes in the left
 *           subtree, recurse on the matching preorder and inorder ranges.
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if(preorder.length != inorder.length) return null;
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0;i<inorder.length;i++){
            map.put(inorder[i], i);
        }
        TreeNode root = build(preorder, 0, preorder.length-1, inorder, 0, inorder.length-1, map);
        return root;
    }

    TreeNode build(int[] preorder, int preStart, int preEnd, int[] inorder, int inStart, int inEnd,           Map<Integer, Integer> map){
        if(preStart > preEnd || inStart > inEnd){
            return null;
        }
        TreeNode root = new TreeNode(preorder[preStart]);
        int inRoot = map.get(root.val);
        // Size of the left subtree; it tells how far the left part extends in preorder
        int numsLeft = inRoot - inStart;
        root.left = build(preorder, preStart+1, preStart+numsLeft, inorder, inStart, inRoot-1, map);
        root.right = build(preorder, preStart+numsLeft+1, preEnd, inorder, inRoot+1, inEnd, map);
        return root;
    }
}
//https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/