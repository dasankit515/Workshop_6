package wsp6;

import java.util.ArrayList;
import java.util.Collections;

public class Task14 {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(3);
        numbers.add(5);
        numbers.add(7);
        numbers.add(9);

        Collections.sort(numbers);
        System.out.println("Sorted list: " + numbers);

        int target = 5;
        int index = Collections.binarySearch(numbers, target);

        if (index >= 0) {
            System.out.println("Found " + target + " at index: " + index);
        } else {
            System.out.println(target + " not found");
        }
    }
}
