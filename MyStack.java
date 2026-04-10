
public class MyStack<T extends Comparable<T>> {

    private final MyLinkedList<T> list = new MyLinkedList<>();

    public void push(T item) {
        list.addFirst(item);
    }

    public T pop() {
        if (isEmpty()) throw new RuntimeException("Stack is empty");
        T value = list.getFirst();
        list.removeFirst();
        return value;
    }

    public T peek() {
        if (isEmpty()) throw new RuntimeException("Stack is empty");
        return list.getFirst();
    }

    public boolean isEmpty() { return list.size() == 0; }

    public int size() { return list.size(); }

    @Override
    public String toString() { return list.toString(); }
}
