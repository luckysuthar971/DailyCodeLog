package HashMap;
import java.util.*;

public class Count {
    public static void main(String[] args) {
        HashMap<Integer, Integer> map = new HashMap<>();

        int a [] = {5, 2, 5, 3, 2, 5, 4};

        for(int num : a){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        System.out.println(map);
    }    
}
