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
            return ' ';
        }
        char value = stackarr[top];
        top--;
        return value;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the parenthesis:");
        String userinp = sc.nextLine();

        Stack stack = new Stack(userinp.length());
        boolean balanced = true;

        for (int i = 0; i < userinp.length(); i++) {
            char ch = userinp.charAt(i);

            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);                       
            } else if (ch == ')' || ch == '}' || ch == ']') {
                if (stack.isEmpty()) {                 
                    balanced = false;
                    break;
                }
                char open = stack.pop();
                if ((ch == ')' && open != '(') || (ch == '}' && open != '{') || (ch == ']' && open != '[')) {    
                    balanced = false;
                    break;
                }
            }
        }

        if (balanced && stack.isEmpty()) {
            System.out.println("Balanced");
        } else {
            System.out.println("Not Balanced");
        }
    }
}
