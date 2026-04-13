package wsp6;

import java.util.Stack;

public class Task6 {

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

        System.out.println("Original sentence: " + sentence);
        System.out.println("Reversed sentence: " + reversed.toString().trim());
    }

    public static void main(String[] args) {
        Task6 t = new Task6();
        t.reverseSentence("Hello World");
    }
}
