import java.util.*;

import javax.management.RuntimeErrorException;

public class StackPractice {

    int stack[];
    int capacity;
    int top;

    StackPractice(int size) {
        capacity = size;
        stack = new int[capacity];
        top = -1;
    }

    // push operation
    public void Push(int val) {
        if (top == capacity - 1) {
            System.out.println("Stack is overflow ! ");
            return;
        }

        top++;
        stack[top] = val;
    }

    // pop operation
    public int Pop() {
        if (top == -1) {
            throw new RuntimeException("Stack Underflow");
        }

        int val = stack[top];
        top--;

        return val;
    }

    // Peek operation
    public int Peek() {
        if (top == -1) {
            System.out.println("Stack is empty ! ");
        }

        return stack[top];
    }

    // isempty operation
    public boolean isEmpty() {
        return top == -1;
    }

    // size
    public int Size() {
        return top + 1;
    }

    // display
    public void display() {
        for (int i = 0; i <= top; i++) {
            System.out.print(stack[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        StackPractice s = new StackPractice(5);

        s.Push(10);
        s.Push(20);
        s.Push(30);
        s.Push(40);
        s.Push(50);

        s.Pop();
        s.display();

        System.out.println("Top element : " + s.Peek());
        System.out.println("Cheking if stack is empty : " + s.isEmpty());
        System.out.println("Size of stack : " + s.Size());
    }
}
