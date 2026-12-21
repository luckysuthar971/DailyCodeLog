package HashMap;
import java.util.*;

public class NonRepeating {
    public static void main(String[] args) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] a = {4, 5, 1, 2, 0, 4, 1, 2};

        for(int num : a){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int res = 0;
        for(int num : a){
            if(map.get(num) == 1){
                res = num;
                break;
            }
        }
        System.out.println("Non repeating number : " + res);
    }    
}
