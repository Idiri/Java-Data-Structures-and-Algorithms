package LinkedList;

import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {

        // LinkedList = stores Nodes in 2 parts (data + address)
        // Nodes are in non-consecutive memory locations
        // Elements are linked using pointers
        //                Singly Linked List
        //       Node                Node                Node
        //  [data | address ] -> [data | address] -> [data | address]
        //                Doubly Linked List
        //          Node                         Node
        // [address | data | address] <-> [address | data | address]
        //
        //          advantages?
        //  1. Dynamic Data Structure (allocates needed memory while running
        //  2. Insertion and Deletion of Nodes is easy. O(1)
        //  3. No/Low memory waste
        //          disadvantages?
        //  1. Greater memory usage (additional pointer)
        //  2. No random access of elements (no index [i])
        //  3. Accessing/searching elements is more time consuming. O(n)
        //
        //          Uses?
        //  1. Implement Stacks/Queues
        //  2. GPS navigation
        //  3. music playlist
        // ********************************************************************


        LinkedList<String> linkedlist = new LinkedList<>();

        linkedlist.offer("A");
        linkedlist.offer("B");
        linkedlist.offer("C");
        linkedlist.offer("D");
        linkedlist.offer("F");
        //linkedlist.poll();

        linkedlist.add(4, "E");
        linkedlist.remove("E");

        System.out.println(linkedlist.peekFirst());
        System.out.println(linkedlist.peekLast());
        linkedlist.addFirst("0");
        linkedlist.addLast("G");
        String first = linkedlist.removeFirst();
        String last = linkedlist.removeLast();

        System.out.println(linkedlist);
    }
}
