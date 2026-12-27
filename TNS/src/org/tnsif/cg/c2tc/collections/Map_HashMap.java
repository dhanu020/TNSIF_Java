package org.tnsif.cg.c2tc.collections;

import java.util.Map;
import java.util.HashMap;

public class Map_HashMap {
    public static void main(String[] args) {

        Map<Integer, Integer> map = new HashMap<>();

        map.put(1, 100);
        map.put(2, 200);
        map.put(3, 300);
        map.put(4, 400);

        System.out.println("Initial Map: " + map);

        int valueForKey1 = map.get(1);
        System.out.println("Value for key 1: " + valueForKey1);

        map.put(2, 250);
        System.out.println("Map after updating key 2: " + map);

        map.remove(3);
        System.out.println("Map after removing key 3: " + map);

        boolean hasKey = map.containsKey(1);
        System.out.println("Map contains key 1: " + hasKey);

        System.out.println(map);

        map.clear();
        System.out.println(map);
    }
}