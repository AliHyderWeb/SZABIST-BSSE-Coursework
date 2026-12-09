import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<String> namelist = new ArrayList<>();
        int choice = 0;

        do {
            System.out.println("Enter Your Choice: \n1.Insert \n2.Remove \n3.Update \n4.Clear \n5.Display \n6.Exit");
            choice = sc.nextInt();
            sc.nextLine();   

            if (choice == 1) {
                System.out.println("Enter Value to insert");
                String value = sc.nextLine();
                namelist.add(value);
                System.out.println(value + " inserted");

            } else if (choice == 2) {
                System.out.println("Enter Value to delete");
                String value = sc.nextLine();
                if (namelist.remove(value)) {
                    System.out.println(value + " removed");
                } else {
                    System.out.println(value + " not found in list");
                }

            } else if (choice == 3) {
                System.out.println("Enter The Index you want to update");
                int index = sc.nextInt();
                sc.nextLine();
                if (index < 0 || index >= namelist.size()) {
                    System.out.println("Invalid index! List size is " + namelist.size());
                } else {
                    System.out.println("Enter the Value you want to update");
                    String value = sc.nextLine();
                    namelist.set(index, value);
                    System.out.println("Index " + index + " updated");
                }

            } else if (choice == 4) {
                namelist.clear();
                System.out.println("List cleared");

            } else if (choice == 5) {
                System.out.println("List: " + namelist);

            } else if (choice == 6) {
                System.out.println("Program ended");

            } else {
                System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }
}
