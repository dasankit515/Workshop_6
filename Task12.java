package wsp6;

import java.util.ArrayList;
import java.util.Collections;

public class Task12 {

    public void sortIntegers() {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(5);
        numbers.add(2);
        numbers.add(9);
        numbers.add(1);
        numbers.add(7);

        Collections.sort(numbers);
        System.out.println("Sorted ascending: " + numbers);

        Collections.sort(numbers, Collections.reverseOrder());
        System.out.println("Sorted descending: " + numbers);
    }

    public void binarySearch() {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(3);
        numbers.add(5);
        numbers.add(7);
        numbers.add(9);

        Collections.sort(numbers);
        int index = Collections.binarySearch(numbers, 5);
        if (index >= 0) {
            System.out.println("Found 5 at index: " + index);
        } else {
            System.out.println("5 not found");
        }
    }

    public static void main(String[] args) {
        Task12 t = new Task12();
        t.sortIntegers();
        t.binarySearch();
    }
}
