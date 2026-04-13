package wsp6;

import java.util.HashMap;

public class Task11 {

    HashMap<String, String> countryCapitals = new HashMap<>();

    public void initialize() {
        countryCapitals.put("Nepal", "Kathmandu");
        countryCapitals.put("India", "New Delhi");
        countryCapitals.put("USA", "Washington DC");
        countryCapitals.put("UK", "London");
        countryCapitals.put("Japan", "Tokyo");
    }

    public void printMap(HashMap<String, String> map) {
        for (String country : map.keySet()) {
            System.out.println(country + " -> " + map.get(country));
        }
    }

    public String getCapital(String country) {
        return countryCapitals.get(country);
    }

    public boolean containsCapital(String capital) {
        return countryCapitals.containsValue(capital);
    }

    public void iterateMap() {
        for (String country : countryCapitals.keySet()) {
            System.out.println("Country: " + country + ", Capital: " + countryCapitals.get(country));
        }
    }

    public static void main(String[] args) {
        Task11 t = new Task11();
        t.initialize();

        System.out.println("Printing all country-capital pairs:");
        t.printMap(t.countryCapitals);

        System.out.println("Capital of India: " + t.getCapital("India"));
        System.out.println("Contains Tokyo? " + t.containsCapital("Tokyo"));

        System.out.println("Iterating through the map:");
        t.iterateMap();
    }
}
