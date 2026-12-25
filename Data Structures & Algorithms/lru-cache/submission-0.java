public class LRUListNode {
    private final Integer key;
    private final Integer value;
    private LRUListNode next;
    private LRUListNode previous;

    public LRUListNode(Integer key, Integer value) {
        this.key = key;
        this.value = value;
    }

    public void setNext(LRUListNode next) {
        this.next = next;
    }

    public void setPrevious(LRUListNode previous) {
        this.previous = previous;
    }

    public Integer getKey() {
        return key;
    }

    public Integer getValue() {
        return value;
    }

    public LRUListNode getNext() {
        return next;
    }

    public LRUListNode getPrevious() {
        return previous;
    }
}

class LRUCache {

    private final int capacity;
    private final Map<Integer, LRUListNode> cache = new HashMap<>();
    private LRUListNode head = new LRUListNode(0,0);
    private LRUListNode tail = new LRUListNode(0,0);

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.head.setNext(this.tail);
        this.tail.setPrevious(this.head);
    }

    public void put(int key, int value) {
        if (cache.containsKey(key)) {
            remove(cache.get(key));
        }

        LRUListNode newEntry = new LRUListNode(key, value);
        insert(newEntry);
        cache.put(key, newEntry);

        if (cache.size() > capacity) {
            LRUListNode nodeToRemove = head.getNext();
            remove(nodeToRemove);
            cache.remove(nodeToRemove.getKey());
        }
    }

    private void remove(LRUListNode node) {
        LRUListNode previous = node.getPrevious();
        LRUListNode next = node.getNext();

        previous.setNext(next);
        next.setPrevious(previous);
    }

    private void insert(LRUListNode node) {
        LRUListNode previous = this.tail.getPrevious();
        previous.setNext(node);

        node.setPrevious(previous);
        node.setNext(this.tail);

        this.tail.setPrevious(node);
    }

    public int get(int key) {
        LRUListNode targetEntry = cache.getOrDefault(key, null);
        if (Objects.isNull(targetEntry)) {
            return -1;
        }

        LRUListNode previous = targetEntry.getPrevious();
        LRUListNode next = targetEntry.getNext();

        previous.setNext(next);
        next.setPrevious(previous);

        targetEntry.setPrevious(tail.getPrevious());
        targetEntry.setNext(tail);

        tail.getPrevious().setNext(targetEntry);
        tail.setPrevious(targetEntry);

        return targetEntry.getValue();

    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */