public class DLL {

    private Node head;
    private Node tail;
    private int size;

    public DLL() {
        this.size = 0;
    }

    public void InsertFirst(int val) {
        Node node = new Node(val);
        node.next = head;
        node.prev = null;
        if (head == null) {
            head = node;
            tail = node;
            node.next = null;
            node.prev = null;
        }
        head = node;
        size++;
    }

    public void InsertLast(int val) {
        if (tail == null) {
            InsertFirst(val);
            return;
        }
        Node node = new Node(val);
        node.prev = tail;
        tail.next = node;
        node.next = null;
        tail = node;
        size++;
    }

    public void Insert(int val, int index) {
        if (index == 0) {
            InsertFirst(val);
            return;
        }
        if (index == size - 1) {
            InsertLast(val);
            return;
        }

        Node temp = head;
        for (int i = 0; i < index - 1; i++) {
            temp = temp.next;
        }
        Node temp2 = temp.next;
        Node node = new Node(val, temp.next, temp);
        temp.next = node;
        temp2.prev = node;

        size++;
    }

    public int FirstDelete() {
        if (head == null) {
            return 0;
        }

        int val = head.val;
        size--;

        if (head == tail) {
            head = null;
            tail = null;
            return val;
        }
        head = head.next;
        head.prev = null;
        return val;

    }

    public int LastDelete() {
        if (size <= 1) {
            return FirstDelete();
        }
        if (tail == null) {
            return 0;
        }

        int val = tail.val;
        tail = tail.prev;
        tail.next = null;

        size--;
        return val;
    }

    public int Delete(int index) {
        if (index == 0) {
            return FirstDelete();
        }
        if (index == size - 1) {
            return LastDelete();
        }

        Node temp = head;
        for (int i = 0; i < index; i++) {
            temp = temp.next;
        }
        int val = temp.next.val;
        Node temp2 = temp.next.next;
        temp.next = temp2;
        temp2.prev = temp;

        size--;
        return val;
    }

    public int Find(int index) {
        Node temp = head;
        for (int i = 1; i <= index; i++) {
            temp = temp.next;
        }

        return temp.val;
    }

    public void display() {
        if (size == 0) {
            System.out.println("List is empty, please add elements ");
        }
        Node temp = head;
        while (temp != null) {

            if (temp == tail) {
                System.out.print(temp.val);
            } else {
                System.out.print(temp.val + " -> ");
            }
            temp = temp.next;
        }
        System.out.println();
    }

    private class Node {
        private int val;
        private Node next;
        private Node prev;

        public Node(int val) {
            this.val = val;
        }

        public Node(int val, Node next, Node prev) {
            this.val = val;
            this.next = next;
            this.prev = prev;
        }
    }
}