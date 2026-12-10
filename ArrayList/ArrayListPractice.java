import java.util.*;

public class ArrayListPractice {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        // adding 10 elements and print them
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        list.add(7);
        list.add(8);
        list.add(9);
        list.add(10);

        System.out.println("All elements of list : " + list);
        System.out.println("====================");

        // finding max and min value of list
        int small = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int num : list) {
            if (num > max) {
                max = num;
            }
            if (num < small) {
                small = num;
            }
        }
        System.out.println("Largest value of list : " + max);
        System.out.println("Smallest value of list : " + small);
        System.out.println("====================");

        // removing particular value
        System.out.println("List before removing 7 : " + list);
        list.remove(Integer.valueOf(7));
        System.out.println("List after removing 7 : " + list);
        System.out.println("====================");

        // Search to check if number exits
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter to check in list : ");
        int n = sc.nextInt();
        boolean check = false;

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) == n) {
                System.out.println("Element found at index : " + i + " for value of : " + n);
                check = true;
            }

        }
        if (!check) {
            System.out.println("No elements found for : " + n + " value");
        }
        System.out.println("====================");

        // reverse the list
        ArrayList<Integer> temp = new ArrayList<>();
        for (int i = list.size() - 1; i >= 0; i--) {
            temp.add(list.get(i));
        }
        System.out.println("Reverse of list : " + temp);

        // remove the duplicate
        ArrayList<Integer> dup = new ArrayList<>();
        dup.add(10);
        dup.add(10);
        dup.add(20);
        dup.add(30);
        dup.add(20);

        System.out.println("list before removing duplicates : " + dup);
        for (int i = 0; i < dup.size(); i++) {
            for (int j = i + 1; j < dup.size(); j++) {
                if (dup.get(i) == dup.get(j)) {
                    dup.remove(j);
                }
            }
        }
        System.out.println("After removing duplicates : " + dup);
        sc.close();
    }
}
