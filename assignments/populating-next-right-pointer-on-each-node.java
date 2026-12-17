/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

/**
 * Problem: Populating Next Right Pointers in Each Node
 *          (https://leetcode.com/problems/populating-next-right-pointers-in-each-node/)
 * Approach: Use the next pointers already set on one level to wire the level below, so no queue is
 *           needed. For each node on the level: left.next = right, and right.next = the left child
 *           of the node's next neighbour. Then move down to the leftmost node of the next level.
 *           Relies on the tree being perfect.
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public Node connect(Node root) {
        if(root == null) return null;
        Node current = root;
        while(current.left!=null){
            Node temp = current;
            while(current != null){
                current.left.next = current.right;
                // Bridge the gap between two sibling subtrees using this level's next links
                current.right.next = current.next == null ? null : current.next.left;
                current = current.next;
            }
            current = temp.left;
        }
        return root;
    }
}
//https://leetcode.com/problems/populating-next-right-pointers-in-each-node/