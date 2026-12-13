import  java.util.*;

public class InBuiltQueue {
    public static void main(String[] args) {
        Queue<Integer> q = new ArrayDeque<>();

        q.offer(10);
        q.offer(20);
        q.offer(30);
        q.offer(40);
        q.offer(50);

        System.out.println(q);

        q.poll();
        System.out.println("Front element : " + q.peek());
        System.out.println("Checking for 30 : " + q.contains(30));


        System.out.println("Final Queue : " + q);
        
    }
}
