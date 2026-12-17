/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

/**
 * Problem: N-ary Tree Preorder Traversal
 *          (https://leetcode.com/problems/n-ary-tree-preorder-traversal/)
 * Approach: Recursive DFS: add the node's value, then visit its children from left to right.
 * Time: O(n)  Space: O(h) recursion
 */
class Solution {
    public List<Integer> preorder(Node root) {
        List<Integer> res = new ArrayList<>();
        traverse(root, res);
        return res;
    }
    private void traverse(Node root, List<Integer> res){
        if(root == null){
            return;
        }
        res.add(root.val);
        for(Node n: root.children){
            traverse(n, res);
        }
    }
}
//https://leetcode.com/problems/n-ary-tree-preorder-traversal/