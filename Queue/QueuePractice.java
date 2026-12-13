public class QueuePractice {

    int queue[];
    int front;
    int rear;
    int capacity;

    public QueuePractice(int size) {
        capacity = size;
        queue = new int[capacity];
        front = -1;
        rear = -1;
    }

    public void enqueue(int val) {
        if (rear == capacity - 1) {
            System.out.println("Queue overflow error ! ");
            return;
        }

        rear++;
        queue[rear] = val;

        if (front == -1) {
            front = 0;
        }

    }

    public int dequeue() {
        if (front == -1 || front > rear) {
            System.out.println("Queue underflow error ! ");
            return -1;
        }

        int removed = queue[front];
        front++;

        if (front > rear) {
            front = -1;
            rear = -1;
        }

        return removed;
    }

    public int Peek() {
        if (front == -1) {
            throw new RuntimeException("Queue don't have elements !");
        }

        return queue[front];
    }

    public boolean isEmpty() {
        return front == -1;
    }

    public int size() {
        if (front == -1) {
            System.out.println("Queue doesn't have elements ");
        }

        return rear - front + 1;
    }

    public void display() {
        if (front == -1) {
            System.out.println("Queue doesn't have elements ");
            return;
        }

        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }

        System.out.println();
    }


    public static void main(String[] args) {
        QueuePractice q = new QueuePractice(5);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);

        q.dequeue();
        q.dequeue();

        q.display();

        System.out.println("Front element of Queue : " + q.Peek());
        System.out.println("Cheking if Queue is empty : " + q.isEmpty());
        System.out.println("Size of Queue : " + q.size());
    }
}
