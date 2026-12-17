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
 * Problem: Maximum Twin Sum of a Linked List
 *          (https://leetcode.com/problems/maximum-twin-sum-of-a-linked-list/)
 * Approach: Fast/slow pointers find the middle (the length is even, so fast.next.next is safe)
 *           while the first half's values are pushed onto a stack. Walking the second half and
 *           popping pairs each node with its twin in reverse order; track the maximum sum.
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public int pairSum(ListNode head) {
        Stack<Integer> st = new Stack<>();
        ListNode slow = head;
        ListNode fast = head;
        while(fast != null){
            st.push(slow.val);
            slow = slow.next;
            fast = fast.next.next;
        }
        int max = 0;
        while(slow!=null){
            max = Math.max(max, slow.val + st.pop());
            slow = slow.next;
        }
        return max;
    }
}
//https://leetcode.com/problems/maximum-twin-sum-of-a-linked-list/