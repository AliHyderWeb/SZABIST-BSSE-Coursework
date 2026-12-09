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
            System.out.println(valuetopush + " pushed");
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
        Stack s = new Stack();
        s.push("mango");
        s.push("grapes");
        s.push("banana");
        s.push("watermelon");

        s.pop();
        System.out.println("Top element of stack is: " + s.peek());
    }
}
