package lab1.ex2;

public class SinglyLinkedList<E> {

    public static class Node<E> {
        private E element;
        private Node<E> next;

        public Node(E e, Node<E> n) {
            element = e;
            next = n;
        }

        public E getElement() { return element; }
        public Node<E> getNext() { return next; }
    }

    private Node<E> head = null;
    private Node<E> tail = null;
    private int size = 0;

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }
    public Node<E> head() { return head; }

    public void addLast(E e) {
        Node<E> newest = new Node<>(e, null);
        if (isEmpty()) head = newest;
        else tail.next = newest;
        tail = newest;
        size++;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node<E> walk = head;
        while (walk != null) {
            sb.append(walk.element);
            walk = walk.next;
            if (walk != null) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    // Helper to find previous node (returns null if node is head or not found)
    private Node<E> findPrev(Node<E> target) {
        if (target == null || target == head) return null;
        Node<E> walk = head;
        while (walk != null && walk.next != target) {
            walk = walk.next;
        }
        return walk; // null means target not found
    }

    /**
     * Swap two nodes by changing links, not their element values.
     * node1 and node2 are references to nodes in the list.
     */
    public void swapNodes(Node<E> node1, Node<E> node2) {
        if (node1 == null || node2 == null) return;
        if (node1 == node2) return;

        Node<E> prev1 = findPrev(node1);
        Node<E> prev2 = findPrev(node2);

        // If either node is not in the list, do nothing
        if (node1 != head && prev1 == null) return;
        if (node2 != head && prev2 == null) return;

        // If node1 is head, prev1 is null. Same for node2.
        // 1) Connect prev1 to node2 (or update head)
        if (prev1 != null) prev1.next = node2;
        else head = node2;

        // 2) Connect prev2 to node1 (or update head)
        if (prev2 != null) prev2.next = node1;
        else head = node1;

        // 3) Swap their next pointers
        Node<E> temp = node1.next;
        node1.next = node2.next;
        node2.next = temp;

        // 4) Fix tail if needed
        if (node1.next == null) tail = node1;
        else if (node2.next == null) tail = node2;
    }
}
