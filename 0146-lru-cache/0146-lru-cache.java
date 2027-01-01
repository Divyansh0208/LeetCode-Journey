    class ListNode {
        int key;
        int val;
        ListNode prev;
        ListNode next;
        public ListNode(int key, int val){
            this.key = key;
            this.val = val;
        }
    }
class LRUCache {
    Map<Integer, ListNode> map;
    ListNode head;
    ListNode tail;
    int capacity;
    public LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();
        head = new ListNode(-1, -1);
        tail = new ListNode(-1, -1);
        head.next = tail;
        tail.prev = head;
    }
    public int get(int key) {
        if(!map.containsKey(key)) return -1;
        else {
            ListNode node = map.get(key);
            remove(node);
            add(node);
            return node.val;
        }
    }
    public void put(int key, int value) {
        if(!map.containsKey(key)){
            ListNode newNode = new ListNode(key, value);
            add(newNode);
            map.put(key, newNode);
        } else {
            ListNode nodeTobeDeleted = map.get(key);
            remove(nodeTobeDeleted);
            ListNode newNode = new ListNode(key, value);
            add(newNode);
            map.put(key, newNode);
        }
        if(capacity < map.size()){
            ListNode leastUsedNode = head.next;
            remove(leastUsedNode);
            map.remove(leastUsedNode.key);
        }
    }
    public void add(ListNode node){
        ListNode actualTail = tail.prev;
        actualTail.next = node;
        node.prev = actualTail;
        node.next = tail;
        tail.prev = node;
    }

    public void remove(ListNode node){
        node.prev.next = node.next;
        node.next.prev = node.prev;

    }
}