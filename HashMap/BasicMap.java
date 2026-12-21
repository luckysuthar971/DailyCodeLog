package HashMap;

import java.util.*;

public class BasicMap {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(101, "Lucky");
        map.put(102, "Madan");
        map.put(103, "Parth");
        map.put(104, "Jeet");
        map.put(105, "Aaryan");

        System.out.println(map);

        map.put(102, "Jay");

        System.out.println(map);

        System.out.println("Checking key : " + map.containsKey(103));
        System.out.println("Cheking value : " + map.containsValue("Jeet"));

        // iteration methods
        // 1. key
        for (int num : map.keySet()) {
            System.out.println(num);
        }

        // 2. values
        for (String num : map.values()) {
            System.out.println(num);
        }

        // 3.both ket and value
       for(Map.Entry<Integer, String> entry : map.entrySet()){
            System.out.println(entry.getKey() + " " + entry.getValue());
       } 
    }
}
