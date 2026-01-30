package lab1.ex1;

public class Main {
    public static void main(String[] args) {

        DoublyLinkedList<Integer> L = new DoublyLinkedList<>();
        DoublyLinkedList<Integer> M = new DoublyLinkedList<>();

        L.addLast(1);
        L.addLast(2);
        L.addLast(3);

        M.addLast(4);
        M.addLast(5);

        System.out.println("Before:");
        System.out.println("L = " + L + " size=" + L.size());
        System.out.println("M = " + M + " size=" + M.size());

        DoublyLinkedList.concatenate(L, M);

        System.out.println("\nAfter concatenate(L, M):");
        System.out.println("L = " + L + " size=" + L.size());
        System.out.println("M = " + M + " size=" + M.size());
    }
}
