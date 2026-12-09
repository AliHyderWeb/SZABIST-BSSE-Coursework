import java.util.Scanner;
 
class Stack {
    int capacity;
    int top = -1;
    char[] stackarr;
 
    Stack(int capacity) {
        this.capacity = capacity;
        stackarr = new char[capacity];
    }

    boolean isEmpty() {
        return top == -1;
    }

    boolean isFull() {
        return top == capacity - 1;
    }

    void push(char valuetopush) {
        if (isFull()) {
            System.out.println("Stack overflow...");
        } else {
            top++;
            stackarr[top] = valuetopush;
        }
    }

    char pop() {
        if (isEmpty()) {
            System.out.println("Stack underflow...");
            return ' ';
        }
        char value = stackarr[top];
        top--;
        return value;
    }

    char peek() {
        return stackarr[top];
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter word:");
        String str = sc.nextLine();                   
        char[] splitword = str.toCharArray();         

        Stack stack = new Stack(splitword.length);    
 
        for (char c : splitword) {
            stack.push(c);
        }
 
        int i = 0;
        while (!stack.isEmpty()) {
            splitword[i] = stack.pop();
            i++;
        }

        String reversed = new String(splitword);      
        System.out.println("Original user input was: " + str);
        System.out.println("Reversed form: " + reversed);
    }
}
