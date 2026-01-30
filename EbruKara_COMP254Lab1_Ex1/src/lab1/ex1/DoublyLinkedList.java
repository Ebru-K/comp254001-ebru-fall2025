package lab1.ex1;

public class DoublyLinkedList<E> {

    private static class Node<E> {
        E element;
        Node<E> prev;
        Node<E> next;

        Node(E e, Node<E> p, Node<E> n) {
            element = e;
            prev = p;
            next = n;
        }
    }

    private Node<E> header;
    private Node<E> trailer;
    private int size = 0;

    public DoublyLinkedList() {
        header = new Node<>(null, null, null);
        trailer = new Node<>(null, header, null);
        header.next = trailer;
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    public void addLast(E e) {
        insertBetween(e, trailer.prev, trailer);
    }

    private void insertBetween(E e, Node<E> predecessor, Node<E> successor) {
        Node<E> newest = new Node<>(e, predecessor, successor);
        predecessor.next = newest;
        successor.prev = newest;
        size++;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node<E> walk = header.next;
        while (walk != trailer) {
            sb.append(walk.element);
            walk = walk.next;
            if (walk != trailer) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    /**
     * Concatenate list M onto the end of list L.
     * After this, L contains elements of L then M.
     * M becomes empty (still valid with its own sentinels).
     */
    public static <E> void concatenate(DoublyLinkedList<E> L, DoublyLinkedList<E> M) {
        if (M.isEmpty()) return;

        // Last real node of L (could be header if L empty)
        Node<E> lastL = L.trailer.prev;

        // First real node of M
        Node<E> firstM = M.header.next;
        Node<E> lastM = M.trailer.prev;

        // Connect last of L to first of M
        lastL.next = firstM;
        firstM.prev = lastL;

        // Connect last of M to trailer of L
        lastM.next = L.trailer;
        L.trailer.prev = lastM;

        // Update size of L
        L.size += M.size;

        // Make M empty again (restore M sentinels to point to each other)
        M.header.next = M.trailer;
        M.trailer.prev = M.header;
        M.size = 0;
    }
}
