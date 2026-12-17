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
 * Problem: Reverse Linked List II (https://leetcode.com/problems/reverse-linked-list-ii/)
 * Approach: Walk to position left, remembering the node before it (connection) and the first node
 *           of the segment (tail, which becomes the segment's end). Reverse right - left + 1 nodes
 *           in place, then reconnect: connection (or head) points to the new segment start and tail
 *           points to the node after the segment.
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if(head == null || head.next == null) return head;
        ListNode prev = null;
        ListNode curr = head;
        while(left>1){
            prev = curr;
            curr = curr.next;
            left--;
            right--;
        }

        ListNode connection = prev;
        ListNode tail = curr;
        while(right>0){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
            right--;
        }

        if(connection != null){
            connection.next = prev;
        }else{
            head = prev;
        }
        tail.next = curr;
        return head;
    }
}
//https://leetcode.com/problems/reverse-linked-list-ii/