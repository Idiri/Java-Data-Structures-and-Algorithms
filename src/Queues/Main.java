package Queues;

import java.util.LinkedList;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {

        //  Queue = FIFO data structure. First-in First-out (ex. A line of people)
        //          A collection designed for holding elements prior to processing
        //          Linear data structure
        //          add = enqueue, offer()
        //          remove = dequeue, poll()

        Queue<String> queue = new LinkedList<String>();

        queue.offer("Karen");
        queue.offer("Chad");
        queue.offer("Harold");
        queue.offer("Harold");

        //System.out.println(queue.contains("Harold"));
        //queue.poll();

        System.out.println(queue);

        // Where are queues useful?
        // 1. Keyboard Buffer (letters should appear on the screen in the order they're pressed)
        // 2. Printer queue (print jobs should be completed in order)
        // 3. Used in linkedlists, priorityqueues, breadth-first search
    }
}
