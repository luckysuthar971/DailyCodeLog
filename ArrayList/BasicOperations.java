import java.util.ArrayList;
import java.util.Iterator;

public class BasicOperations {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        // add method
        list.add(1);
        list.add(2);
        list.add(3);
        System.out.print("Adding elements : ");
        System.out.println(list);
        System.out.println("====================");

        // get method
        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(10);
        list2.add(20);
        list2.add(30);
        list2.add(40);
        list2.add(50);

        int index = list2.get(2);
        System.out.print("Elements : ");
        System.out.println(list2);
        System.out.println("2nd element : " + index);
        System.out.println("====================");

        // set method
        ArrayList<Integer> list3 = new ArrayList<>();
        list3.add(11);
        list3.add(12);
        list3.add(13);
        list3.add(14);
        list3.add(15);

        int res = list3.set(2, 17);
        System.out.println("Elements : " + list3);
        System.out.println("Inserting 17 on 2nd index : " + res);
        System.out.println("====================");

        // remove method
        ArrayList<Integer> list4 = new ArrayList<>();
        list4.add(6);
        list4.add(7);
        list4.add(8);
        list4.add(9);
        list4.add(10);

        System.out.println("Elements : " + list4);
        System.out.println("Removing 7 from by index value : " + list4.remove(1));
        System.out.println("Removing 9 from it's value : " + list4.remove(Integer.valueOf(9)));
        System.out.println("After removal : " + list4);
        System.out.println("====================");

        // size method
        ArrayList<Integer> list5 = new ArrayList<>();
        list5.add(1);
        list5.add(2);
        list5.add(3);
        list5.remove(2);

        System.out.println("Size of list : " + list5.size());
        System.out.println("====================");

        // contains method
        ArrayList<Integer> list6 = new ArrayList<>();
        list6.add(5);
        list6.add(9);
        list6.add(12);
        list6.add(21);

        System.out.println("Checking if list contains 9 : " + list6.contains(9));
        System.out.println("Chechking is list contains 30 : " + list6.contains(30));
        System.out.println("====================");

        // isEmpty method
        ArrayList<Integer> list7 = new ArrayList<>();
        System.out.println("Is list is Empty : " + list7.isEmpty());
        list7.add(12);
        System.out.println("Is list Empty : " + list7.isEmpty());
        System.out.println("====================");

        // clear method
        ArrayList<String> list8 = new ArrayList<>();
        list8.add("Lucky");
        list8.add("Madan");
        list8.add("Parth");
        System.out.println("List before clear : " + list8);
        list8.clear();
        System.out.println("List after clear : " + list8);
        System.out.println("====================");

        // iterating through normal for loop
        ArrayList<Integer> li = new ArrayList<>();
        li.add(10);
        li.add(20);
        li.add(30);
        li.add(40);
        li.add(50);

        System.out.println("Using normal for loop :");
        for(int i = 0;i < li.size();i++){
            System.out.println(li.get(i));
        }
        //Enhaced for loop
        System.out.println("Using Enhaced for loop : ");
        for(int num : li){
            System.out.println(num);
        }

        //using iterator
        System.out.println("Using iterator class : ");
        Iterator <Integer> itr = li.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }


    }
}
