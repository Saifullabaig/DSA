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
 * Problem: Remove Nth Node From End of List
 *          (https://leetcode.com/problems/remove-nth-node-from-end-of-list/)
 * Approach: Fast/slow pointers starting from a dummy node. Move fast n steps ahead, then move both
 *           until fast is at the last node; slow is now just before the node to delete, so unlink
 *           slow.next. The dummy handles removing the head.
 * Time: O(L)  Space: O(1)
 */
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode start = new ListNode(0);
        start.next = head;
        ListNode fast = start;
        ListNode slow = start;
        for(int i=1;i<=n;i++){
            fast = fast.next;
        }
        while(fast.next!=null){
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
        return start.next;
    }
}
//https://leetcode.com/problems/remove-nth-node-from-end-of-list/