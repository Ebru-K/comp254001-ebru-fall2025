package lab1.ex3;

public class CircularlyLinkedList<E> implements Cloneable {

    private static class Node<E> {
        private E element;
        private Node<E> next;

        public Node(E e, Node<E> n) {
            element = e;
            next = n;
        }

        public E getElement() { return element; }
        public Node<E> getNext() { return next; }
        public void setNext(Node<E> n) { next = n; }
    }

    private Node<E> tail = null; // tail.next is head
    private int size = 0;

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    public E first() {
        if (isEmpty()) return null;
        return tail.getNext().getElement();
    }

    public void addLast(E e) {
        Node<E> newest = new Node<>(e, null);
        if (isEmpty()) {
            newest.setNext(newest); // points to itself
            tail = newest;
        } else {
            newest.setNext(tail.getNext()); // new points to head
            tail.setNext(newest);           // old tail points to new
            tail = newest;                  // new becomes tail
        }
        size++;
    }

    public String toString() {
        if (isEmpty()) return "[]";
        StringBuilder sb = new StringBuilder("[");
        Node<E> walk = tail.getNext(); // head
        for (int i = 0; i < size; i++) {
            sb.append(walk.getElement());
            walk = walk.getNext();
            if (i < size - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    @Override
    public CircularlyLinkedList<E> clone() {
        CircularlyLinkedList<E> other = new CircularlyLinkedList<>();
        if (this.isEmpty()) return other;

        Node<E> walk = this.tail.getNext(); // head
        for (int i = 0; i < this.size; i++) {
            other.addLast(walk.getElement());
            walk = walk.getNext();
        }
        return other;
    }
}
