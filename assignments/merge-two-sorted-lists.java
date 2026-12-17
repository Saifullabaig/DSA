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
 * Problem: Merge Two Sorted Lists (https://leetcode.com/problems/merge-two-sorted-lists/)
 * Approach: Dummy head and a tail pointer: repeatedly link the smaller head and advance it, then
 *           attach whatever remains of the other list.
 * Time: O(m + n)  Space: O(1)
 */
class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode preHead = new ListNode(-1);
        ListNode curr = preHead;
        while(list1 != null && list2 != null){
            if(list1.val <= list2.val){
                curr.next = list1;
                list1 = list1.next;
            }else{
                curr.next = list2;
                list2 = list2.next;
            }
            curr = curr.next;
        }
        curr.next = list1 == null ? list2 : list1;
        return preHead.next;
    }
}
//https://leetcode.com/problems/merge-two-sorted-lists/