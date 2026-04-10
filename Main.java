/**
 * Tests for all data structures: MyArrayList, MyLinkedList,
 * MyStack, MyQueue, and MyMinHeap.
 */
public class Main {

    public static void main(String[] args) {
        testMyArrayList();
        testMyLinkedList();
        testMyStack();
        testMyQueue();
        testMyMinHeap();
    }

    // ── MyArrayList ───────────────────────────────────────────────────────

    static void testMyArrayList() {
        System.out.println("===== MyArrayList =====");
        MyArrayList<Integer> list = new MyArrayList<>();

        // add / size
        list.add(3); list.add(1); list.add(4); list.add(1); list.add(5);
        System.out.println("After add 3,1,4,1,5:  " + list);         // [3, 1, 4, 1, 5]
        System.out.println("size: " + list.size());                   // 5

        // addFirst / addLast
        list.addFirst(0);
        list.addLast(9);
        System.out.println("addFirst(0), addLast(9): " + list);       // [0, 3, 1, 4, 1, 5, 9]

        // add at index
        list.add(3, 99);
        System.out.println("add(3, 99): " + list);                    // [0, 3, 1, 99, 4, 1, 5, 9]

        // get / getFirst / getLast
        System.out.println("get(3): " + list.get(3));                 // 99
        System.out.println("getFirst: " + list.getFirst());           // 0
        System.out.println("getLast:  " + list.getLast());            // 9

        // set
        list.set(3, 42);
        System.out.println("set(3, 42): " + list);                    // [0, 3, 1, 42, 4, 1, 5, 9]

        // indexOf / lastIndexOf / exists
        System.out.println("indexOf(1):     " + list.indexOf(1));     // 2
        System.out.println("lastIndexOf(1): " + list.lastIndexOf(1)); // 5
        System.out.println("exists(42): "  + list.exists(42));        // true
        System.out.println("exists(100): " + list.exists(100));       // false

        // remove
        list.remove(3);
        System.out.println("remove(3): " + list);                     // [0, 3, 1, 4, 1, 5, 9]
        list.removeFirst();
        System.out.println("removeFirst: " + list);                   // [3, 1, 4, 1, 5, 9]
        list.removeLast();
        System.out.println("removeLast: " + list);                    // [3, 1, 4, 1, 5]

        // sort
        list.sort();
        System.out.println("sort: " + list);                          // [1, 1, 3, 4, 5]

        // toArray
        Object[] arr = list.toArray();
        System.out.print("toArray: [");
        for (int i = 0; i < arr.length; i++) System.out.print(arr[i] + (i < arr.length-1?", ":""));
        System.out.println("]");

        // iterator
        System.out.print("iterator: ");
        for (int v : list) System.out.print(v + " ");
        System.out.println();

        // clear
        list.clear();
        System.out.println("after clear, size: " + list.size());      // 0
        System.out.println();
    }

    // ── MyLinkedList ──────────────────────────────────────────────────────

    static void testMyLinkedList() {
        System.out.println("===== MyLinkedList =====");
        MyLinkedList<String> list = new MyLinkedList<>();

        list.add("banana"); list.add("apple"); list.add("cherry");
        System.out.println("After add banana,apple,cherry: " + list);

        list.addFirst("avocado");
        list.addLast("date");
        System.out.println("addFirst(avocado), addLast(date): " + list);

        list.add(2, "blueberry");
        System.out.println("add(2, blueberry): " + list);

        System.out.println("get(2): "    + list.get(2));
        System.out.println("getFirst: "  + list.getFirst());
        System.out.println("getLast:  "  + list.getLast());

        list.set(2, "BLUEBERRY");
        System.out.println("set(2, BLUEBERRY): " + list);

        System.out.println("indexOf(apple):     " + list.indexOf("apple"));
        System.out.println("lastIndexOf(apple): " + list.lastIndexOf("apple"));
        System.out.println("exists(cherry): "  + list.exists("cherry"));
        System.out.println("exists(mango):  "  + list.exists("mango"));

        list.remove(2);
        System.out.println("remove(2): " + list);
        list.removeFirst();
        System.out.println("removeFirst: " + list);
        list.removeLast();
        System.out.println("removeLast: " + list);

        list.sort();
        System.out.println("sort: " + list);

        Object[] arr = list.toArray();
        System.out.print("toArray: [");
        for (int i = 0; i < arr.length; i++) System.out.print(arr[i] + (i < arr.length-1?", ":""));
        System.out.println("]");

        System.out.print("iterator: ");
        for (String s : list) System.out.print(s + " ");
        System.out.println();

        list.clear();
        System.out.println("after clear, size: " + list.size());
        System.out.println();
    }

    // ── MyStack ───────────────────────────────────────────────────────────

    static void testMyStack() {
        System.out.println("===== MyStack =====");
        MyStack<Integer> stack = new MyStack<>();

        stack.push(10); stack.push(20); stack.push(30);
        System.out.println("After push 10,20,30: " + stack);  // [30, 20, 10]
        System.out.println("peek: " + stack.peek());           // 30
        System.out.println("pop:  " + stack.pop());            // 30
        System.out.println("pop:  " + stack.pop());            // 20
        System.out.println("size: " + stack.size());           // 1
        System.out.println("isEmpty: " + stack.isEmpty());     // false
        stack.pop();
        System.out.println("isEmpty after last pop: " + stack.isEmpty()); // true
        System.out.println();
    }

    // ── MyQueue ───────────────────────────────────────────────────────────

    static void testMyQueue() {
        System.out.println("===== MyQueue =====");
        MyQueue<Integer> queue = new MyQueue<>();

        queue.enqueue(1); queue.enqueue(2); queue.enqueue(3);
        System.out.println("After enqueue 1,2,3: " + queue);  // [1, 2, 3]
        System.out.println("peek:    " + queue.peek());        // 1
        System.out.println("dequeue: " + queue.dequeue());     // 1
        System.out.println("dequeue: " + queue.dequeue());     // 2
        System.out.println("size: " + queue.size());           // 1
        queue.dequeue();
        System.out.println("isEmpty after last dequeue: " + queue.isEmpty()); // true
        System.out.println();
    }

    // ── MyMinHeap ─────────────────────────────────────────────────────────

    static void testMyMinHeap() {
        System.out.println("===== MyMinHeap =====");
        MyMinHeap<Integer> heap = new MyMinHeap<>();

        heap.insert(5); heap.insert(3); heap.insert(8);
        heap.insert(1); heap.insert(4);
        System.out.println("After inserting 5,3,8,1,4: " + heap);
        System.out.println("getMin: " + heap.getMin());              // 1
        System.out.println("extractMin: " + heap.extractMin());      // 1
        System.out.println("extractMin: " + heap.extractMin());      // 3
        System.out.println("heap after two extractions: " + heap);
        System.out.println("size: " + heap.size());
        System.out.println();
    }
}
