/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/lru-cache/1
 * Platform     : GFG
 * Difficulty   : Hard
 */

class LRUCache {
    class Node{
        int key;
        int val;
        Node prev;
        Node next;
        Node(int key, int val){
            this.key = key;
            this.val = val;
        }
    }
    private final int capacity;
    private final Map<Integer,Node> map = new HashMap<>();
    private final Node head = new Node(0,0);
    private final Node tail = new Node(0,0);
    
    LRUCache(int cap) {
        // code here
        this.capacity = cap;
        head.next = tail;
        tail.prev = head;
        
    }

    public int get(int key) {
        //  code here
        Node node = map.get(key);
        if(node == null) return -1;
        remove(node);
        addToFront(node);
        return node.val;
    }

        
    public void put(int key, int value) {
        //  code here
        Node node = map.get(key);
        if(node != null){
            remove(node);
            addToFront(node);
            node.val = value;
            return;
        }
        node = new Node(key,value);
        addToFront(node);
        map.put(key, node);
        if(map.size()>capacity){
            Node lru = tail.prev;
            remove(lru);
            map.remove(lru.key);
        }
    }
    public void addToFront(Node node){
        head.next.prev = node;
        node.next = head.next;
        head.next = node;
        node.prev = head;
    }
    public void remove(Node node){
        node.next.prev = node.prev;
        node.prev.next = node.next;
    }
}
