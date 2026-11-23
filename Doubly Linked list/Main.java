
public class Main {

    public static void main(String[] args) {

        DLL list = new DLL();

        // 1. InsertFirst()
        System.out.println("----- InsertFirst -----");

        list.InsertFirst(10);
        list.display();

        list.InsertFirst(20);
        list.display();


        // 2. InsertLast()
        System.out.println("\n----- InsertLast -----");

        list.InsertLast(30);
        list.display();

        list.InsertLast(40);
        list.display();


        // 3. Insert()
        System.out.println("\n----- Insert -----");

        list.Insert(25, 2);
        list.display();

        list.Insert(5, 0);
        list.display();


        // 4. Find()
        System.out.println("\n----- Find -----");

        System.out.println("Found: " + list.Find(0));
        list.display();

        System.out.println("Found: " + list.Find(3));
        list.display();


        // 5. FirstDelete()
        System.out.println("\n----- FirstDelete -----");

        System.out.println("Deleted: " + list.FirstDelete());
        list.display();

        System.out.println("Deleted: " + list.FirstDelete());
        list.display();


        // 6. LastDelete()
        System.out.println("\n----- LastDelete -----");

        System.out.println("Deleted: " + list.LastDelete());
        list.display();

        System.out.println("Deleted: " + list.LastDelete());
        list.display();


        // 7. Delete()
        System.out.println("\n----- Delete -----");

        System.out.println("Deleted: " + list.Delete(1));
        list.display();

        System.out.println("Deleted: " + list.Delete(0));
        list.display();


        // Final Display
        System.out.println("\n----- Final List -----");

        list.display();
    }
}
