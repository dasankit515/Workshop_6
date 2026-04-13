package wsp6;

import java.util.Stack;

public class Task5 {

    public void stackOperations() {
        Stack<String> tasks = new Stack<>();

        tasks.push("Read");
        tasks.push("Write");
        tasks.push("Code");

        System.out.println("Popped task: " + tasks.pop());

        tasks.push("Debug");
        tasks.push("Test");

        System.out.println("Peek top task: " + tasks.peek());

        System.out.println("Final stack: " + tasks);
    }

    public void reverseSentence(String sentence) {
        Stack<String> stack = new Stack<>();
        String[] words = sentence.split(" ");
        for (String word : words) {
            stack.push(word);
        }

        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop()).append(" ");
        }

        System.out.println("Reversed sentence: " + reversed.toString().trim());
    }

    public static void main(String[] args) {
        Task5 t = new Task5();
        t.stackOperations();
        t.reverseSentence("Hello World");
    }
}
