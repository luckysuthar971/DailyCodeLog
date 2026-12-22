
import java.util.*;

public class ContactBook {
    public static void main(String[] args) {
        HashMap<String, String> map = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("===== CONTACT BOOK =====\n" + //
                    "\n" + //
                    "1. Add Contact\n" + //
                    "2. Search Contact\n" + //
                    "3. Update Contact\n" + //
                    "4. Delete Contact\n" + //
                    "5. Display All Contacts\n" + //
                    "6. Exit\n" + //
                    "\n" + //
                    "Enter your choice:");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.println("Enter name : ");
                    String s = sc.nextLine().trim();
                    System.out.println("Enter Contact no. : ");
                    String s2 = sc.next().trim();

                    if (!s2.matches("[6-9][0-9]{9}")) {
                        System.out.println("Invalid phone number!");
                    } else if (map.containsKey(s)) {
                        System.out.println("Contact already exists!");
                    } else {
                        map.put(s, s2);
                        System.out.println("Contact added successfully!");
                    }
                    break;
                case 2:
                    System.out.println("Enter Record to search, name or contact : ");
                    String s3 = sc.nextLine().trim();
                    if (map.containsKey(s3)) {
                        System.out.println("Name : " + s3);
                        System.out.println("Contact info. : " + map.get(s3));
                    } 
                    else if (map.containsValue(s3)){
                        System.out.println("Name : " );
                    }
                    else {
                        System.out.println("Record doesn't exist ! ");
                    }
                    break;
                case 3:
                    System.out.println("Enter name to update it's info. : ");
                    String str = sc.nextLine().trim();
                    if (map.containsKey(str)) {
                        System.out.println("Enter new Contact : ");
                        String str2 = sc.next().trim();
                        if (str2.matches("[6-9][0-9]{9}")) {
                            map.put(str, str2);
                            System.out.println("Record Updated Successfully");
                        } else {
                            System.out.println("Record not found ! ");
                        }
                    }
                    break;
                case 4:
                    System.out.println("Enter name to delete record : ");
                    String str3 = sc.nextLine().trim();
                    if (map.containsKey(str3)) {
                        map.remove(str3);
                        System.out.println("Record deleted successfully");
                    } else {
                        System.out.println("Record not found ! ");
                    }
                    break;
                case 5:
                    if (map.isEmpty()) {
                        System.out.println("Contact Book is empty!");
                    } else {
                        for (Map.Entry<String, String> entry : map.entrySet()) {
                            System.out.println("Name : " + entry.getKey());

                            System.out.println("Contact : " + entry.getValue());
                        }
                    }

                    break;

                case 6:
                    System.out.println("Goodbye !");
                    return;
                default:
                    System.out.println("Invalid Choice ! ");
                    break;
            }
        }
    }
}
