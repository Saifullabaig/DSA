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
 * Problem: Split Linked List in Parts (https://leetcode.com/problems/split-linked-list-in-parts/)
 * Approach: Count the nodes; each of the k parts gets len = total / k nodes and the first total % k
 *           parts get one extra. Walk the list cutting after each part's last node; missing parts
 *           stay null.
 * Time: O(n + k)  Space: O(k) for the output
 */
class Solution {
    public ListNode[] splitListToParts(ListNode head, int k) {
        ListNode[] ans = new ListNode[k];
        int totalLen = 0;
        ListNode it = head;
        while(it != null){
            it = it.next;
            totalLen++;
        }
        int len = totalLen/k;
        int distribute = totalLen%k;

        ListNode prev = null;
        ListNode node = head;
        int i = 0;
        while(node!=null && i<k){
            ans[i] = node;
            for(int j=0;j<len+(distribute > 0 ? 1 : 0); j++){
                prev = node;
                node = node.next;
            }
            prev.next=null;
            i++;
            distribute--;
        }
        return ans;
    }
}
//https://leetcode.com/problems/split-linked-list-in-parts/