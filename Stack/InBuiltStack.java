    import java.util.*;

    public class InBuiltStack {
        public static void main(String[] args) {
            
            Stack<Integer> s = new Stack<>();
            s.push(10);
            s.push(20);
            s.push(30);
            s.push(40);
            s.push(50);

            System.out.println(s);
            s.pop();
            s.pop();

            System.out.println("Top element : " + s.peek());
            System.out.println("Checking if 20 exist : " + s.search(20));
            System.out.println("Cheming if stack is empty : " + s.empty());

            System.out.println("Final stack : " + s);

        }
    }
