public class CircularDoublyLinkedList {

    class Node {
        int value;
        Node previous, next;

        Node(int value) {
            this.value = value;
        }
    }

    private Node firstNode;

    public void insert(int value) {
        Node newNode = new Node(value);

        if (firstNode == null) {
            firstNode = newNode;
            firstNode.next = firstNode;
            firstNode.previous = firstNode;
            return;
        }

        Node lastNode = firstNode.previous;

        newNode.next = firstNode;
        firstNode.previous = newNode;
        newNode.previous = lastNode;
        lastNode.next = newNode;
    }
}