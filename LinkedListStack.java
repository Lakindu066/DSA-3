public class LinkedListStack {

    class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    private Node topNode;

    public void push(int value) {
        Node newNode = new Node(value);
        newNode.next = topNode;
        topNode = newNode;
    }

    public int pop() {
        if (topNode == null) {
            throw new RuntimeException("Empty");
        }

        int removedValue = topNode.value;
        topNode = topNode.next;

        return removedValue;
    }
}