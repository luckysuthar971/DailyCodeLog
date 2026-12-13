package HashSet;
import java.util.*;
public class BasicHashSet {
    public static void main(String[] args) {
        HashSet<Integer> h = new HashSet<>();

        h.add(10);
        h.add(20);
        h.add(30);
        h.add(40);
        h.add(50);

        System.out.println(h);

        h.add(20);
        System.out.println(h);

        System.out.println("Checking if 30 exists : " + h.contains(30));
        h.remove(40);
        System.out.println("Size : " + h.size());

        for(int num : h){
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
