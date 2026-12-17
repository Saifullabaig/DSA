/**
 * Problem: LRU Cache (https://leetcode.com/problems/lru-cache/)
 * Approach: HashMap from key to node plus a doubly linked list with dummy head and tail, most
 *           recently used next to head. get moves the node to the front; put removes any old node,
 *           evicts tail.prev (least recently used) when at capacity, and inserts the new node at
 *           the front. remove/insert also keep the map in sync.
 * Time: O(1) per operation  Space: O(capacity)
 */
class LRUCache {
    Node head = new Node(0, 0);
    Node tail = new Node(0, 0);
    Map<Integer, Node> map = new HashMap<>();
    int capacity;
    public LRUCache(int capacity) {
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        if(map.containsKey(key)){
            Node node = map.get(key);
            remove(node);
            insert(node);
            return node.val;
        }else{
            return -1;
        }
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            remove(map.get(key));
        }
        if(map.size() == capacity){
            remove(tail.prev);
        }
        insert(new Node(key, value));
    }

    private void remove(Node node){
        map.remove(node.key);
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void insert(Node node){
        map.put(node.key, node);
        node.next = head.next;
        head.next = node;
        node.prev = head;
        node.next.prev = node;
    }

    class Node{
        Node next, prev;
        int key, val;
        public Node(int key, int val){
            this.key = key;
            this.val = val;
        }
    }
}
//https://leetcode.com/problems/lru-cache/
/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */