import java.util.Scanner;

class Stack {
    int capacity = 5;
    int top = -1;
    String[] stackarr = new String[capacity];

    boolean isEmpty() {
        return top == -1;
    }

    boolean isFull() {
        return top == capacity - 1;
    }

    void push(String valuetopush) {
        if (isFull()) {
            System.out.println("Stack overflow... " + valuetopush + " not pushed");
        } else {
            top++;
            stackarr[top] = valuetopush;
        }
    }

    void pop() {
        if (isEmpty()) {
            System.out.println("Stack underflow...");
        } else {
            System.out.println(stackarr[top] + " has been deleted");
            top--;
        }
    }

    String peek() {
        if (isEmpty()) {
            return "Stack is empty";
        }
        return stackarr[top];
    }
}

public class Main {
    public static void main(String[] args) {
        Stack stack = new Stack();
        Scanner sc = new Scanner(System.in);

        System.out.println("Push values until stack overflows.");
        while (!stack.isFull()) {
            System.out.println("Enter element:");
            String element = sc.nextLine();
            stack.push(element);
        }
        System.out.println("Stack is full! Stack overflow...");

        System.out.println("*** Pop stack until underflow ***");
        while (!stack.isEmpty()) {
            stack.pop();
        }
        System.out.println("Stack is empty... Stack underflow");
        sc.close();
    }
}
