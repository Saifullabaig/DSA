/*
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}

*/

/**
 * Problem: Odd Even Linked List (mock-test version; same as
 *          https://leetcode.com/problems/odd-even-linked-list/)
 * Approach: Walk the list once and append nodes alternately to an "odd" list and an "even" list,
 *           each with a dummy head and a tail pointer. Then link the odd tail to the even head and
 *           terminate the even list so no cycle is left.
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public Node oddEvenList(Node head) {
      if (head == null || head.next == null) {
          return head;
      }

      Node oddHead = new Node(0);
      Node evenHead = new Node(0);
      Node evenTail = evenHead;
      Node oddTail = oddHead;

      Node current = head;
      boolean isOdd = true;
      while(current!=null){
        if(isOdd){
          oddTail.next = current;
          oddTail = oddTail.next;
        }else{
          evenTail.next = current;
          evenTail = evenTail.next;
        }

        isOdd = !isOdd;
        current = current.next;
      }
      oddTail.next = evenHead.next;
      evenTail.next = null;
      return oddHead.next;
    }
}
