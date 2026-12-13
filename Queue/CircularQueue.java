
public class CircularQueue {

    int cq[];
    int front;
    int rear;
    int size;
    int capacity;

    public CircularQueue(int capacity) {
        this.capacity = capacity;
        cq = new int[capacity];

        front = -1;
        rear = -1;
        size = 0;
    }

    public void enqueue(int val) {
        if (size == capacity) {
            System.out.println("Queue overflow ! ");
            return;
        }

        rear = (rear + 1) % capacity;
        cq[rear] = val;
        size++;

        if (front == -1) {
            front = 0;
        }
    }

    public int dequeue() {
        if (size == 0) {
            System.out.println("Queue underflow ! ");
            return -1;
        }

        int removed = cq[front];
        front = (front + 1) % capacity;
        size--;

        if (size == 0) {
            front = -1;
            rear = -1;  
        }

        return removed;
    }

    public int peek(){
        if(size == 0){
            throw new RuntimeException("Queue is empty ! ");
        }

        return cq[front];
    }

    public boolean isEmpty(){
        return front == -1;
    }

    public int size(){
        return size;
    }

    public void display(){
          if(size == 0){
            throw new RuntimeException("Queue is empty to print ! ");
        }

        for(int i = 0;i < size;i++){
            int index = (front + i) % capacity;
            System.out.print(cq[index] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        CircularQueue c = new CircularQueue(5);
        c.enqueue(1);
        c.enqueue(2);
        c.enqueue(3);
        c.enqueue(4);
        c.enqueue(5);

        c.dequeue();
        c.dequeue();

        c.enqueue(7);

        c.display();

        System.out.println("Peek is : " + c.peek());
        System.out.println("Is empty : " + c.isEmpty());
        System.out.println("Size : " + c.size());

    }

}
