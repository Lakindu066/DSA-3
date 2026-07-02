public class LinkedListFIFOQueue {

    class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    private Node frontNode, rearNode;

    public void enqueue(int value) {
        Node newNode = new Node(value);

        if (rearNode == null) {
            frontNode = rearNode = newNode;
            return;
        }

        rearNode.next = newNode;
        rearNode = newNode;
    }

    public int dequeue() {
        if (frontNode == null) {
            throw new RuntimeException("Empty");
        }

        int removedValue = frontNode.value;
        frontNode = frontNode.next;

        if (frontNode == null) {
            rearNode = null;
        }

        return removedValue;
    }
}