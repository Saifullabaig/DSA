/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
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
 * Problem: Convert Sorted List to Binary Search Tree
 *          (https://leetcode.com/problems/convert-sorted-list-to-binary-search-tree/)
 * Approach: Recursively find the middle of the sublist [head, tail) with slow/fast pointers; it
 *           becomes the root, the part before it the left subtree and the part after it the right
 *           subtree.
 * Time: O(n log n) (each level rescans its sublists)  Space: O(log n) recursion
 */
class Solution {
    public TreeNode sortedListToBST(ListNode head) {
        if(head == null) return null;
        return toBST(head, null);
    }
    private TreeNode toBST(ListNode head, ListNode tail){
        if(head == tail) return null;
        ListNode fast = head;
        ListNode slow = head;
        while(fast!=tail && fast.next!= tail){
            fast = fast.next.next;
            slow = slow.next;
        }
        TreeNode node = new TreeNode(slow.val);
        node.left = toBST(head, slow);
        node.right = toBST(slow.next, tail);
        return node;
    }
}
//https://leetcode.com/problems/convert-sorted-list-to-binary-search-tree/