import java.util.Iterator;

public class DoublyLinkedList<T> implements Iterable<T> {

    private Node head, tail;
    private int numberOfElements;

    public DoublyLinkedList() {
        head = null;
        tail = null;
        numberOfElements = 0;
    }

    // Add to the end
    public void addLast(T item) {
        Node newNode = new Node(item);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.previous = tail;
            tail = newNode;
        }
        numberOfElements++;
    }

    // Add to the start
    public void addFirst(T item) {
        Node newNode = new Node(item);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.previous = newNode;
            head = newNode;
        }
        numberOfElements++;
    }

    // Get element at position
    public T get(int position) {
        if (position < 0 || position >= numberOfElements)
            return null;
        Node current = head;
        for (int i = 0; i < position; i++) {
            current = current.next;
        }
        return current.data;
    }

    // Print forward
    public void print() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null)
                System.out.print(", ");
            current = current.next;
        }
        System.out.println();
    }

    // Print backward
    public void printBackwards() {
        Node current = tail;
        while (current != null) {
            System.out.print(current.data);
            if (current.previous != null)
                System.out.print(", ");
            current = current.previous;
        }
        System.out.println();
    }

    // Remove first occurrence of item
    public boolean remove(T item) {
        if (isEmpty())
            return false;

        Node current = head;
        while (current != null) {
            if (current.data.equals(item)) {
                if (current == head) {
                    head = current.next;
                    if (head != null) {
                        head.previous = null;
                    } else {
                        tail = null; // list became empty
                    }
                } else if (current == tail) {
                    tail = current.previous;
                    tail.next = null;
                } else {
                    current.previous.next = current.next;
                    current.next.previous = current.previous;
                }
                numberOfElements--;
                return true;
            }
            current = current.next;
        }

        return false;
    }

    public boolean isEmpty() {
        return numberOfElements == 0;
    }

    public int getLength() {
        return numberOfElements;
    }

    // Iterator for for-each loops
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Node current = head;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                T data = current.data;
                current = current.next;
                return data;
            }
        };
    }

    // Node class
    private class Node {
        private T data;
        private Node next, previous;

        private Node(T data) {
            this(data, null, null);
        }

        private Node(T data, Node next, Node previous) {
            this.data = data;
            this.next = next;
            this.previous = previous;
        }
    }
}