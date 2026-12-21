package Practice;
import java.util.*;
public class HashMapprac {
    public static void main(String[] args) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int [] a = {1, 2, 2, 3, 1, 2, 4};

        for(int num : a){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        System.out.println("Frequency count : ");
        System.out.println(map);
    }
}
