public class DoublyLinkedListTest {

    public static void main(String[] args) {

        // Uncomment tests you want to run
        // testPrintEmptyListForward();
        // testPrintEmptyListBackward();
        // testEmptyGet();
        testAddFirstAndGet();
        testAddFirstForwards();
        testAddFirstBackwards();
        testAddLastAndGet();
        testAddLastForwards();
        testAddLastBackwards();
        testIsEmpty();
        testGetLength();
        testRemoveFromEmptyList();
        testRemoveFromListWithOneElementNegative();
        testRemoveFromListWithOneElementPositive();
        testRemoveFromListWithTwoElementNegative();
        testRemoveFromListWithTwoElementPositive();
        testRemoveFromListWithThreeElementNegative();
        testRemoveFromListWithThreeElementPositive();
        testIterator(); // Fixed to work
    }

    public static void testPrintEmptyListForward() {
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        System.out.println("Printing empty list forward:");
        list.print();
    }

    public static void testPrintEmptyListBackward() {
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        System.out.println("Printing empty list backward:");
        list.printBackwards();
    }

    public static void testEmptyGet() {
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        System.out.println("The fifth element data in an empty list is " + list.get(5));
    }

    public static void testAddFirstAndGet() {
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.addFirst("Apple");
        list.addFirst("Banana");
        list.addFirst("Cherry");
        list.addFirst("Donut");
        list.addFirst("Donut");
        list.addFirst("End");

        System.out.println("The sixth element should be Apple, and it is: " + list.get(5));
        System.out.println("The fifth element should be Banana, and it is: " + list.get(4));
        System.out.println("The fourth element should be Cherry, and it is: " + list.get(3));
        System.out.println("The second element should be Donut, and it is: " + list.get(1));
        System.out.println("The first element should be End, and it is: " + list.get(0));
    }

    public static void testAddFirstForwards() {
        System.out.println("\n-------------- testAddFirstForwards ------------:");
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.addFirst("Apple");
        list.addFirst("Banana");
        list.addFirst("Cherry");
        list.addFirst("Donut");
        list.addFirst("Donut");
        list.addFirst("End");
        System.out.println("Expected order: End, Donut, Donut, Cherry, Banana, Apple");
        list.print();
        System.out.println("--------- End of testAddFirstForwards -----------:");
    }

    public static void testAddFirstBackwards() {
        System.out.println("\n-------------- testAddFirstBackwards ------------:");
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.addFirst("Apple");
        list.addFirst("Banana");
        list.addFirst("Cherry");
        list.addFirst("Donut");
        list.addFirst("Donut");
        list.addFirst("End");
        System.out.println("Expected order backward: Apple, Banana, Cherry, Donut, Donut, End");
        list.printBackwards();
        System.out.println("--------- End of testAddFirstBackwards -----------:");
    }

    public static void testIsEmpty() {
        System.out.println("\n-------------- testIsEmpty ------------:");
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        System.out.println("isEmpty() should return true: " + list.isEmpty());
        list.addFirst("One");
        System.out.println("isEmpty() should return false: " + list.isEmpty());
        System.out.println("--------- End of testIsEmpty -----------:");
    }

    public static void testGetLength() {
        System.out.println("\n-------------- testGetLength ------------:");
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        System.out.println("getLength() should return 0: " + list.getLength());
        list.addFirst("Apple");
        System.out.println("getLength() should return 1: " + list.getLength());
        list.addLast("Banana");
        System.out.println("getLength() should return 2: " + list.getLength());
        list.addFirst("Cherry");
        System.out.println("getLength() should return 3: " + list.getLength());
        System.out.println("--------- End of testGetLength -----------:");
    }

    public static void testRemoveFromEmptyList() {
        System.out.println("\n-------------- testRemoveFromEmptyList ------------:");
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        System.out.println("Remove from empty list: " + list.remove("something"));
        System.out.println("-------------- End testRemoveFromEmptyList ------------:");
    }

    public static void testRemoveFromListWithOneElementNegative() {
        System.out.println("\n-------------- testRemoveFromListWithOneElementNegative ------------:");
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.addFirst("Apple");
        System.out.println("Remove non-existing: " + list.remove("something"));
        System.out.println("-------------- End ------------:");
    }

    public static void testRemoveFromListWithTwoElementNegative() {
        System.out.println("\n-------------- testRemoveFromListWithTwoElementNegative ------------:");
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.addFirst("Apple");
        list.addFirst("Cherry");
        System.out.println("Remove non-existing: " + list.remove("something"));
        System.out.println("-------------- End ------------:");
    }

    public static void testRemoveFromListWithTwoElementPositive() {
        System.out.println("\n-------------- testRemoveFromListWithTwoElementPositive ------------:");
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.addFirst("Apple");
        list.addFirst("Cherry");
        System.out.println("Remove existing: " + list.remove("Cherry"));
        System.out.println("Expected list: Apple");
        list.print();
        System.out.println("-------------- End ------------:");
    }

    public static void testRemoveFromListWithOneElementPositive() {
        System.out.println("\n-------------- testRemoveFromListWithOneElementPositive ------------:");
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.addFirst("Apple");
        System.out.println("Remove existing: " + list.remove("Apple"));
        System.out.println("Expected empty list:");
        list.print();
        System.out.println("-------------- End ------------:");
    }

    public static void testRemoveFromListWithThreeElementPositive() {
        System.out.println("\n-------------- testRemoveFromListWithThreeElementPositive ------------:");
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.addLast("Apple");
        list.addLast("Cherry");
        list.addLast("Banana");
        System.out.println("Remove middle: " + list.remove("Cherry"));
        System.out.println("Expected order: Apple, Banana");
        list.print();
        System.out.println("-------------- End ------------:");
    }

    public static void testRemoveFromListWithThreeElementNegative() {
        System.out.println("\n-------------- testRemoveFromListWithThreeElementNegative ------------:");
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.addLast("Apple");
        list.addLast("Cherry");
        list.addLast("Banana");
        System.out.println("Remove non-existing: " + list.remove("something"));
        System.out.println("Expected order: Apple, Cherry, Banana");
        list.print();
        System.out.println("-------------- End ------------:");
    }

    public static void testAddLastAndGet() {
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.addLast("Apple");
        list.addLast("Banana");
        list.addLast("Cherry");
        list.addLast("Donut");
        list.addLast("Donut");
        list.addLast("End");

        System.out.println("The sixth element should be End: " + list.get(5));
        System.out.println("The fifth element should be Donut: " + list.get(4));
        System.out.println("The fourth element should be Donut: " + list.get(3));
        System.out.println("The second element should be Banana: " + list.get(1));
        System.out.println("The first element should be Apple: " + list.get(0));
    }

    public static void testAddLastForwards() {
        System.out.println("\n-------------- testAddLastForwards ------------:");
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.addLast("Apple");
        list.addLast("Banana");
        list.addLast("Cherry");
        list.addLast("Donut");
        list.addLast("Donut");
        list.addLast("End");
        System.out.println("Expected order: Apple, Banana, Cherry, Donut, Donut, End");
        list.print();
        System.out.println("--------- End of testAddLastForwards -----------:");
    }

    public static void testAddLastBackwards() {
        System.out.println("\n-------------- testAddLastBackwards ------------:");
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.addLast("Apple");
        list.addLast("Banana");
        list.addLast("Cherry");
        list.addLast("Donut");
        list.addLast("Donut");
        list.addLast("End");
        System.out.println("Expected backward order: End, Donut, Donut, Cherry, Banana, Apple");
        list.printBackwards();
        System.out.println("--------- End of testAddLastBackwards -----------:");
    }

    public static void testIterator() {
        System.out.println("\n-------------- testIterator ------------:");
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.addLast("Apple");
        list.addLast("Cherry");
        list.addLast("Banana");

        System.out.println("Iterating through the list:");
        for (String item : list) {
            System.out.println(item);
        }
        System.out.println("-------------- End testIterator ------------:");
    }
}