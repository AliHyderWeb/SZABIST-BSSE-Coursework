class LL {

    class node {
        int data;
        node next;

        node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    node head = null;

    void insertAtBeginning(int data) {
        node newnode = new node(data);
        if (head == null) {
            head = newnode;
        } else {
            newnode.next = head;
            head = newnode;
        }
    }

    void insertAtLast(int data) {
        node newnode = new node(data);
        if (head == null) {
            head = newnode;
            return;                  // list was empty, done
        }
        node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newnode;
    }

    void insertByPosition(int pos, int data) {
        if (pos < 0) {
            System.out.println("Invalid position");
            return;
        }
        if (pos == 0) {
            insertAtBeginning(data);
            return;
        }
        node temp = head;
         
        for (int i = 0; i < pos - 1; i++) {
            if (temp == null) {
                break;
            }
            temp = temp.next;
        }
        if (temp == null) {
            System.out.println("Position out of bound");
            return;
        }
        node newnode = new node(data);
        newnode.next = temp.next;     
        temp.next = newnode;          
    }

    void deleteFromBeginning() {
        if (head == null) {
            System.out.println("LinkedList is empty");
        } else {
            head = head.next;
        }
    }

    void deleteAtLast() {
        if (head == null) {
            System.out.println("LinkedList is empty");
        } else if (head.next == null) {
            head = null;
        } else {
            node temp = head;
            while (temp.next.next != null) {
                temp = temp.next;
            }
            temp.next = null;
        }
    }

    void deleteByPosition(int pos) {
        if (head == null) {
            System.out.println("LinkedList is empty");
            return;
        }
        if (pos < 0) {
            System.out.println("Invalid position");
            return;
        }
        if (pos == 0) {
            head = head.next;
            return;
        }
        node temp = head;
         
        for (int i = 0; i < pos - 1; i++) {
            if (temp.next == null) {
                break;
            }
            temp = temp.next;
        }
        if (temp.next == null) {
            System.out.println("Position out of bound");
            return;
        }
        temp.next = temp.next.next;  
    }

    void searching(int dataToSearch) {
        node temp = head;
        int index = 0;
        while (temp != null) {
            if (temp.data == dataToSearch) {
                System.out.println(dataToSearch + " found at position " + index);
                return;
            }
            temp = temp.next;
            index++;
        }
        System.out.println(dataToSearch + " not found");
    }

    void display() {
        node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("Null");
    }
}

public class Main {
    public static void main(String[] args) {
        LL l1 = new LL();

        System.out.println(" Insert at beginning: 1000, 5000, 9000  ");
        l1.insertAtBeginning(1000);
        l1.insertAtBeginning(5000);
        l1.insertAtBeginning(9000);
        l1.display();

        System.out.println(" Delete from beginning  ");
        l1.deleteFromBeginning();
        l1.display();

        System.out.println(" Insert at last: 6000  ");
        l1.insertAtLast(6000);
        l1.display();

        System.out.println("  Insert 7000 at position 1 ");
        l1.insertByPosition(1, 7000);
        l1.display();

         
    }
}
