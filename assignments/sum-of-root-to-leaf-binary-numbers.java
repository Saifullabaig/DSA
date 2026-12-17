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
 * Problem: Sum of Root To Leaf Binary Numbers
 *          (https://leetcode.com/problems/sum-of-root-to-leaf-binary-numbers/)
 * Approach: DFS carrying the binary number read so far: at each node shift left and add the bit (2
 *           * sum + val). Leaves return their number, and inner nodes return the sum over both
 *           children.
 * Time: O(n)  Space: O(h) recursion
 */
class Solution {
    public int sumRootToLeaf(TreeNode root) {
        return find(root, 0);
    }
    private int find(TreeNode root, int sum){
        if(root == null) return 0;
        sum = (2*sum) + root.val;
        if(root.left == null && root.right == null) return sum;
        return find(root.left, sum) + find(root.right, sum);
    }
}
//https://leetcode.com/problems/sum-of-root-to-leaf-binary-numbers/