/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

/**
 * Problem: Copy List with Random Pointer
 *          (https://leetcode.com/problems/copy-list-with-random-pointer/)
 * Approach: Interleaving trick without a hash map: (1) insert each node's copy right after it, (2)
 *           set copy.random = original.random.next, (3) unweave the list into the original and the
 *           copy.
 * Time: O(n)  Space: O(1) extra besides the copy
 */
class Solution {
    public Node copyRandomList(Node head) {
        Node iter = head;
        Node front = head;
        // step1: create copies
        while(iter != null){
            front = iter.next;
            Node copy = new Node(iter.val);
            iter.next = copy;
            copy.next = front;
            iter = front;
        }

        // step2: create random pointers
        iter = head;
        while(iter != null){
            if(iter.random != null){
                // The copy of any node X sits at X.next
                iter.next.random = iter.random.next;
            }
            iter = iter.next.next;
        } 

        // step3: separate copy and original
        iter = head;
        Node copy = new Node(0);
        Node pseudoHead = copy;
        while(iter!=null){
            front = iter.next.next;

            copy.next = iter.next;
            copy = copy.next;

            iter.next = front;
            iter = front;
        }
        return pseudoHead.next;
    }
}
//https://leetcode.com/problems/copy-list-with-random-pointer/