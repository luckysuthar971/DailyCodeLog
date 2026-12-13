package HashSet;
import java.util.*;
public class Converting {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);

        System.out.println("List element : " + list);

        HashSet<Integer> set = new HashSet<>();
        for(int num : list){
            set.add(num);
        }

        System.out.println("Same list element in hash set : " + set);
    }
}
