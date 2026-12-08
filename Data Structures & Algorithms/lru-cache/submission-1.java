class LRUCache {

    class Node {
        
        int value;
        int key;
        Node prev;
        Node next;
        
        public Node(int value, int key) {
            this.value = value;
            this.key = key;
        }
    }
        
        public void remove(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }

        public void insert(Node node) {
            node.prev = start;
            node.next = start.next;
            start.next = node;
            start.next.next.prev = node;
        }
        
    

    Node start;
    Node end;

    HashMap<Integer, Node> map;

    int capacity;

    public LRUCache(int capacity) {
        this.start = new Node(0, 0);
        this.end = new Node(0, 0);
        start.next = end;
        end.prev = start;
        this.map = new HashMap<>();
        this.capacity = capacity;
    }
    
    public int get(int key) {
        if (map.containsKey(key)) {
            Node cur = map.get(key);
            remove(map.get(key));
            insert(cur);
            return cur.value;
        } else return -1;
    }
    
    public void put(int key, int value) {
        
        if (map.containsKey(key)) {
            Node cur = map.get(key);
            cur.value = value;
            map.put(key, cur);
            remove(map.get(key));
            insert(cur);
            return;
        }

        Node cur = new Node(value, key);

        if (map.size() == capacity) {
            Node lru = end.prev;
            remove(lru);
            map.remove(lru.key);
        }
        map.put(key, cur);
        insert(cur);
    }
}
