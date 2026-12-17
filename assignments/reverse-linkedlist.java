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
 * Problem: Reverse Linked List (https://leetcode.com/problems/reverse-linked-list/)
 * Approach: Iterative reversal with prev/curr/next pointers: point each node back to prev, then
 *           advance. prev ends at the new head.
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public ListNode reverseList(ListNode head) {
        if(head == null) return null;
        ListNode curr = head;
        ListNode prev = null;
        while(curr!=null){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
        
    }
}
//https://leetcode.com/problems/reverse-linked-list/