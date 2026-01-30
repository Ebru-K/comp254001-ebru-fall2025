package lab1.ex3;

public class Main {
    public static void main(String[] args) {

        CircularlyLinkedList<String> original = new CircularlyLinkedList<>();
        original.addLast("A");
        original.addLast("B");
        original.addLast("C");

        System.out.println("Original: " + original);

        CircularlyLinkedList<String> copy = original.clone();

        System.out.println("Cloned:   " + copy);
    }
}
