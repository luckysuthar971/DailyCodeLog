package HashMap;
import java.util.*;

public class Majority {
    public static void main(String[] args) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int a [] = {2, 2, 1, 1, 2, 2, 2};

        for(int num : a){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int res = -1;
        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            if(entry.getValue() > a.length / 2){
                res = entry.getKey();
            }
        }
        System.out.println("Majority element : " + res);
    }    
}
