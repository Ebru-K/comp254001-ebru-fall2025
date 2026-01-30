package lab1.ex2;

public class Main {
    public static void main(String[] args) {

        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.addLast(40);

        // Get references to nodes by traversing from head
        SinglyLinkedList.Node<Integer> node1 = list.head();               // 10
        SinglyLinkedList.Node<Integer> node2 = list.head().getNext().getNext(); // 30

        System.out.println("Before swap:");
        System.out.println(list);

        list.swapNodes(node1, node2);

        System.out.println("After swap (10 and 30 swapped):");
        System.out.println(list);
    }
}
