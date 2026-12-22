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
 * Problem: Maximum Binary Tree (https://leetcode.com/problems/maximum-binary-tree/)
 * Approach: The file holds two versions. (1) Solution, monotonic decreasing stack: for each value,
 *           pop smaller nodes and hang the last popped one as its left child, then attach it as the
 *           right child of the larger node left on top; the bottom of the stack is the root. O(n)
 *           time, O(n) space. (2) SolutionRecursive, divide and conquer: pick the maximum in [l, r]
 *           as root and build the left and right subarrays recursively. O(n^2) worst case (sorted
 *           input), O(n) recursion depth. Rename it to Solution to submit it.
 * Time: O(n) stack version / O(n^2) recursive version  Space: O(n)
 */
class Solution {
    public TreeNode constructMaximumBinaryTree(int[] nums) {
        Deque<TreeNode> st = new LinkedList<>();
        for(int n: nums){
            TreeNode curr = new TreeNode(n);
            while(!st.isEmpty() && st.peek().val < n){
                // Smaller nodes to the left of curr become its left subtree; the last popped is the largest of them
                curr.left = st.pop();
            }
            if(!st.isEmpty()){
                // The nearest larger value to the left takes curr as its right child
                st.peek().right = curr;
            }
            st.push(curr);
        }
        return st.isEmpty() ? null : st.removeLast();
    }
}

class SolutionRecursive {
    public TreeNode constructMaximumBinaryTree(int[] nums) {
        if(nums==null || nums.length==0) return null;
        return helper(nums,0,nums.length-1);
    }
    public TreeNode helper(int[] nums, int l,int r){
        if(l>r) return null;
        if(l==r) return new TreeNode(nums[l]);
        int maxIdx = l;
        // find maxmium element
        for(int i=l;i<=r;i++){
            if(nums[i]>nums[maxIdx]) maxIdx = i;
        }
        TreeNode root = new TreeNode(nums[maxIdx]);
        root.left = helper(nums, l, maxIdx-1);
        root.right = helper(nums, maxIdx+1, r);
        return root;
    }
}

//https://leetcode.com/problems/maximum-binary-tree/