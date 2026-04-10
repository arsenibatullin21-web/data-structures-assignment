import java.util.Iterator;


public class MyLinkedList<T extends Comparable<T>> implements MyList<T> {

    // ── Inner node class ─────────────────────────────────────────────────


    private class MyNode {
        T element;
        MyNode next;
        MyNode prev;

        MyNode(T element) {
            this.element = element;
        }
    }

    // ── Fields ────────────────────────────────────────────────────────────

    private MyNode head;
    private MyNode tail;
    private int size;

    // ── Helpers ───────────────────────────────────────────────────────────

    private void checkIndex(int index) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
    }

    private MyNode nodeAt(int index) {
        MyNode current;
        if (index < size / 2) {
            current = head;
            for (int i = 0; i < index; i++) current = current.next;
        } else {
            current = tail;
            for (int i = size - 1; i > index; i--) current = current.prev;
        }
        return current;
    }

    // ── MyList methods ────────────────────────────────────────────────────

    @Override
    public void add(T item) {
        MyNode node = new MyNode(item);
        if (tail == null) {         // empty list
            head = tail = node;
        } else {
            node.prev = tail;
            tail.next = node;
            tail = node;
        }
        size++;
    }

    @Override
    public void set(int index, T item) {
        checkIndex(index);
        nodeAt(index).element = item;
    }

    @Override
    public void add(int index, T item) {
        if (index < 0 || index > size)
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        if (index == size) { add(item); return; }
        if (index == 0)    { addFirst(item); return; }

        MyNode successor = nodeAt(index);
        MyNode predecessor = successor.prev;
        MyNode node = new MyNode(item);

        node.next = successor;
        node.prev = predecessor;
        predecessor.next = node;
        successor.prev = node;
        size++;
    }

    @Override
    public void addFirst(T item) {
        MyNode node = new MyNode(item);
        if (head == null) {
            head = tail = node;
        } else {
            node.next = head;
            head.prev = node;
            head = node;
        }
        size++;
    }

    @Override
    public void addLast(T item) { add(item); }

    @Override
    public T get(int index) {
        checkIndex(index);
        return nodeAt(index).element;
    }

    @Override
    public T getFirst() {
        if (head == null) throw new IndexOutOfBoundsException("List is empty");
        return head.element;
    }

    @Override
    public T getLast() {
        if (tail == null) throw new IndexOutOfBoundsException("List is empty");
        return tail.element;
    }

    @Override
    public void remove(int index) {
        checkIndex(index);
        MyNode node = nodeAt(index);

        if (node.prev != null) node.prev.next = node.next;
        else head = node.next;          // removing head

        if (node.next != null) node.next.prev = node.prev;
        else tail = node.prev;          // removing tail

        // Null out links to prevent memory leaks / loops
        node.next = null;
        node.prev = null;
        size--;
    }

    @Override
    public void removeFirst() {
        if (head == null) throw new IndexOutOfBoundsException("List is empty");
        remove(0);
    }

    @Override
    public void removeLast() {
        if (tail == null) throw new IndexOutOfBoundsException("List is empty");
        remove(size - 1);
    }

    @Override
    public void sort() {
        if (size < 2) return;
        for (MyNode i = head; i != null; i = i.next) {
            MyNode minNode = i;
            for (MyNode j = i.next; j != null; j = j.next) {
                if (j.element.compareTo(minNode.element) < 0) minNode = j;
            }
            // Swap element values
            T temp = i.element;
            i.element = minNode.element;
            minNode.element = temp;
        }
    }

    @Override
    public int indexOf(Object object) {
        int index = 0;
        for (MyNode n = head; n != null; n = n.next, index++) {
            if (object == null ? n.element == null : object.equals(n.element)) return index;
        }
        return -1;
    }

    @Override
    public int lastIndexOf(Object object) {
        int index = size - 1;
        for (MyNode n = tail; n != null; n = n.prev, index--) {
            if (object == null ? n.element == null : object.equals(n.element)) return index;
        }
        return -1;
    }

    @Override
    public boolean exists(Object object) { return indexOf(object) != -1; }

    @Override
    public Object[] toArray() {
        Object[] arr = new Object[size];
        int i = 0;
        for (MyNode n = head; n != null; n = n.next) arr[i++] = n.element;
        return arr;
    }

    @Override
    public void clear() {
        // Null out all links to prevent memory leaks and avoid stale loops
        MyNode current = head;
        while (current != null) {
            MyNode next = current.next;
            current.prev = null;
            current.next = null;
            current = next;
        }
        head = tail = null;
        size = 0;
    }

    @Override
    public int size() { return size; }

    // ── Iterator ──────────────────────────────────────────────────────────

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private MyNode cursor = head;

            @Override public boolean hasNext() { return cursor != null; }

            @Override public T next() {
                T val = cursor.element;
                cursor = cursor.next;
                return val;
            }
        };
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (MyNode n = head; n != null; n = n.next) {
            sb.append(n.element);
            if (n.next != null) sb.append(", ");
        }
        return sb.append("]").toString();
    }
}
