## 01. LRU Cache

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/lru-cache/1)

### Problem Description

**Task:** Design a data structure that works like a LRU Cache. Here cap denotes the capacity of the cache and Q denotes the number of queries. Query can be of two types:
PUT x y: sets the value of the key x with value y
GET x: gets the value of key x if present else returns -1.
The LRUCache class has two methods get() and put() which are defined as follows.
get(key): returns the value of the key if it already exists in the cache otherwise returns -1.
put(key, value): if the key is already present, update its value. If not present, add the key-value pair to the cache. If the cache reaches its capacity it should remove the least recently used item before inserting the new item.
In the constructor of the class the capacity of the cache should be initialized.

#### Examples

##### Example 1

- **Input:**
```text
cap = 2, Q = 2, Queries = [["PUT", 1, 2], ["GET", 1]]
```
- **Output:**
```text
[2]
```
- **Explanation:** Cache Size = 2 ["PUT", 1, 2] will insert the key-value pair (1, 2) in the cache, ["GET", 1] will print the value corresponding to Key 1, ie 2.

##### Example 2

- **Input:**
```text
cap = 2, Q = 8, Queries = [["PUT", 1, 2], ["PUT", 2, 3], ["PUT", 1, 5], ["PUT", 4, 5], ["PUT", 6, 7], ["GET", 4], ["PUT", 1, 2], ["GET", 3]]Output: [5, -1]
```
- **Explanation:** Cache Size = 2 ["PUT", 1, 2] will insert the pair (1,2) in the cache. ["PUT", 2, 3] will insert the pair (2,3) in the cache: 1- > 2, 2- > 3(the most recently used one is kept at the rightmost position) ["PUT", 1, 5] will replace the value of 1 from 2 to 5 : 2 - > 3, 1 - > 5 ["PUT", 4, 5] : 1 - > 5, 4 - > 5 (Cache size is 2, hence we delete the least recently used key-value pair) ["PUT", 6, 7] : 4 - > 5, 6 - > 7 ["GET", 4] : Prints 5 (The cache now looks like 6 - > 7, 4- > 5) ["PUT", 1, 2] : 4 - > 5, 1 - > 2 (Cache size is 2, hence we delete the least recently used key-value pair) ["GET", 3] : No key value pair having key = 3. Hence, -1 is printed.

#### Constraints

- **1.** `1 ≤ cap ≤ 10³¹ ≤ Q ≤ 10⁵¹ ≤ x, y ≤ 10⁴`

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(1) for both get() and put()
- **Expected Auxiliary Space Complexity:** O(1) for both get() and put()

### Accepted Solutions (4)

#### Solution 1 (Java)

- **Submitted:** 2026-12-09 07:42:01
- **Status:** Correct
- **Marks:** 0

```java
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
```

#### Solution 2 (Java)

- **Submitted:** 2026-12-09 07:40:30
- **Status:** Correct
- **Marks:** 0

```java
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
```

#### Solution 3 (Java)

- **Submitted:** 2026-12-09 07:36:20
- **Status:** Correct
- **Marks:** 0

```java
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
```

#### Solution 4 (Java)

- **Submitted:** 2026-12-09 07:35:52
- **Status:** Correct
- **Marks:** 8

```java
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
```

*Generated on: 12/8/2026, 8:12:35 PM*