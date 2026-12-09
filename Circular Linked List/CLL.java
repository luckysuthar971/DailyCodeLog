public class CLL {

    private Node head;
    private Node tail;
    private int size;

    public CLL() {
        this.size = 0;
    }

    public void InsertFirst(int val) {
        Node node = new Node(val);
        if (head == null) {
            head = node;
            tail = node;
            node.next = head;
        }
        node.next = head;
        head = node;
        tail.next = head;

        size++;
    }

    public void InsertLast(int val) {
        Node node = new Node(val);
        if (tail == null) {
            InsertFirst(val);
            return;
        }
        tail.next = node;
        tail = node;
        tail.next = head;

        size++;
    }

    public void display() {
        Node temp = head;
        if (size == 0) {
            System.out.println("No elements, Please enter elements ! ");
            return;
        }
        do {
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        } while (temp != head);

        System.out.println("HEAD");
    }

    public void Insert(int index, int val) {
        Node node = new Node(val);
        if (index == 0) {
            InsertFirst(val);
            return;
        } else if (index == size) {
            InsertLast(val);
            return;
        }
        if (index < 0 || index > size) {
            System.out.println("Invalid Operation !");
            return;
        }
        Node temp = head;
        for (int i = 0; i < index - 1; i++) {
            temp = temp.next;
        }
        Node temp2 = temp.next;
        temp.next = node;
        node.next = temp2;

        size++;
    }

    public void DeleteFirst() {
        if (size == 0) {
            System.out.println("List is already empty !");
            return;
        }
        if (size == 1) {
            head = null;
            tail = null;
            size--;
            return;
        }
        head = head.next;
        tail.next = head;

        size--;
    }

    public void DeleteLast() {
        if (size == 0) {
            System.out.println("List is already empty !");
            return;
        }
        if (size == 1) {
            head = null;
            tail = null;
            size--;
            return;
        }
        Node temp = head;
        for (int i = 0; i < size - 2; i++) {
            temp = temp.next;
        }
        temp.next = head;
        tail = temp;

        size--;
    }

    public void Delete(int index) {
        if (size == 0) {
            System.out.println("List is already empty !");
            return;
        }
        if (index == 0) {
            DeleteFirst();
            return;
        }
        if (index == size - 1) {
            DeleteLast();
            return;
        }
        if (index < 0 || index >= size) {
            System.out.println("Invalid Index!");
            return;
        }
        Node temp = head;
        for (int i = 0; i < index - 1; i++) {
            temp = temp.next;
        }
        temp.next = temp.next.next;

        size--;
    }

    public int Find(int val) {
        if (head == null) {
            return -1;
        }

        Node temp = head;
        int counter = 0;

        do {
            if (temp.val == val) {
                return counter;
            }

            temp = temp.next;
            counter++;

        } while (temp != head);

        return -1;
    }

    public int Get(int index) {
        if (index < 0 || index >= size) {
            System.out.println("Invalid Index!");
            return -1;
        }

        Node temp = head;
        for (int i = 0; i < index; i++) {
            temp = temp.next;
        }

        return temp.val;
    }

    private class Node {
        int val;
        Node next;

        public Node(int val) {
            this.val = val;
        }

        public Node(int val, Node next) {
            this.val = val;
            this.next = next;
        }
    }
}
