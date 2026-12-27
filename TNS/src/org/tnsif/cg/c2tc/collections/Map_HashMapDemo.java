package org.tnsif.cg.c2tc.collections;

import java.util.Map;
import java.util.HashMap;

public class Map_HashMapDemo {

    public static void main(String[] args) {

        // Creating HashMap
        Map<Integer, Integer> map = new HashMap<>();

        // Adding elements
        map.put(1, 100);
        map.put(2, 200);
        map.put(3, 300);
        map.put(4, 400);

        // Display initial map
        System.out.println("Initial Map: " + map);

        // Getting value using key
        int valueForKey1 = map.get(1);
        System.out.println("Value for key 1: " + valueForKey1);

        // Updating value
        map.put(2, 250);
        System.out.println("Map after updating key 2: " + map);

        // Removing element
        map.remove(3);
        System.out.println("Map after removing key 3: " + map);

        // Checking whether key exists
        boolean hasKey = map.containsKey(1);
        System.out.println("Map contains key 1: " + hasKey);

        // Display map
        System.out.println("Current Map: " + map);

        // Clearing all elements
        map.clear();
        System.out.println("Map after clearing: " + map);
    }
}