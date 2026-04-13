package wsp6;

import java.util.ArrayDeque;

public class Task7 {

    public void queueOperations() {
        ArrayDeque<String> printQueue = new ArrayDeque<>();

        printQueue.add("Document1");
        printQueue.add("Document2");
        printQueue.add("Document3");

        System.out.println("Dequeued: " + printQueue.poll());

        printQueue.add("Document4");
        printQueue.add("Document5");

        System.out.println("Next job: " + printQueue.peek());

        System.out.println("Print queue: " + printQueue);
    }

    public static void main(String[] args) {
        Task7 t = new Task7();
        t.queueOperations();
    }
}
