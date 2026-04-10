
public class MyMinHeap<T extends Comparable<T>> {

    private final MyArrayList<T> heap = new MyArrayList<>();

    // ── Index helpers ─────────────────────────────────────────────────────

    private int parent(int i) { return (i - 1) / 2; }
    private int leftChild(int i)  { return 2 * i + 1; }
    private int rightChild(int i) { return 2 * i + 2; }

    private void swap(int i, int j) {
        T tmp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, tmp);
    }

    // ── Heap operations ───────────────────────────────────────────────────

    private void heapifyUp(int i) {
        while (i > 0 && heap.get(i).compareTo(heap.get(parent(i))) < 0) {
            swap(i, parent(i));
            i = parent(i);
        }
    }

    private void heapifyDown(int i) {
        int smallest = i;
        int left  = leftChild(i);
        int right = rightChild(i);

        if (left < heap.size() && heap.get(left).compareTo(heap.get(smallest)) < 0)
            smallest = left;
        if (right < heap.size() && heap.get(right).compareTo(heap.get(smallest)) < 0)
            smallest = right;

        if (smallest != i) {
            swap(i, smallest);
            heapifyDown(smallest);
        }
    }

    // ── Public API ────────────────────────────────────────────────────────

    public void insert(T item) {
        heap.add(item);
        heapifyUp(heap.size() - 1);
    }

    public T extractMin() {
        if (isEmpty()) throw new RuntimeException("Heap is empty");
        T min = heap.get(0);
        T last = heap.get(heap.size() - 1);
        heap.set(0, last);
        heap.removeLast();
        if (!isEmpty()) heapifyDown(0);
        return min;
    }


    public T getMin() {
        if (isEmpty()) throw new RuntimeException("Heap is empty");
        return heap.get(0);
    }

    public boolean isEmpty() { return heap.size() == 0; }

    public int size() { return heap.size(); }

    @Override
    public String toString() { return heap.toString(); }
}
