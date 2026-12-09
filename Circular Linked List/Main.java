
public class Main {

    public static void main(String[] args) {

        CLL list = new CLL();

        // TEST 1: INSERTION
        System.out.println("TEST 1: INSERTION");

        list.InsertFirst(20);
        list.InsertFirst(10);
        list.InsertLast(30);
        list.InsertLast(40);
        list.Insert(2, 25);

        list.display();


        // TEST 2: INSERT AT DIFFERENT INDEX
        System.out.println("\nTEST 2: INSERT AT INDEX");

        list.Insert(0, 5);
        list.Insert(3, 22);
        list.Insert(7, 50);

        list.display();


        // TEST 3: DELETE FIRST
        System.out.println("\nTEST 3: DELETE FIRST");

        list.DeleteFirst();
        list.display();


        // TEST 4: DELETE LAST
        System.out.println("\nTEST 4: DELETE LAST");

        list.DeleteLast();
        list.display();


        // TEST 5: DELETE AT INDEX
        System.out.println("\nTEST 5: DELETE AT INDEX");

        list.Delete(2);
        list.display();


        // TEST 6: FIND
        System.out.println("\nTEST 6: FIND");

        System.out.println("Index of 20: " + list.Find(20));
        System.out.println("Index of 100: " + list.Find(100));


        // TEST 7: GET
        System.out.println("\nTEST 7: GET");

        System.out.println("Element at index 0: " + list.Get(0));
        System.out.println("Element at index 2: " + list.Get(2));


        // TEST 8: SINGLE NODE
        System.out.println("\nTEST 8: SINGLE NODE");

        CLL single = new CLL();

        single.InsertFirst(10);
        single.display();

        single.DeleteLast();
        single.display();

        single.InsertLast(20);
        single.display();

        single.DeleteFirst();
        single.display();


        // TEST 9: EMPTY LIST
        System.out.println("\nTEST 9: EMPTY LIST");

        CLL empty = new CLL();

        empty.display();
        empty.DeleteFirst();
        empty.DeleteLast();
        empty.Delete(0);


        // TEST 10: DUPLICATE VALUES
        System.out.println("\nTEST 10: DUPLICATES");

        CLL duplicate = new CLL();

        duplicate.InsertLast(10);
        duplicate.InsertLast(20);
        duplicate.InsertLast(10);
        duplicate.InsertLast(30);

        duplicate.display();

        System.out.println("Index of 10: " + duplicate.Find(10));
    }
}
