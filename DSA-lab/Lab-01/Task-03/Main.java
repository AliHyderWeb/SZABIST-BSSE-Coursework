import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        int capacity = 8;
        int size = 5;

        int[] AgeArray = new int[capacity];
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 5 Elements of an array :: ");
        for (int i = 0; i < size; i++) {
            AgeArray[i] = sc.nextInt();
        }

        int countershift = 0;

        System.out.println("Enter position: ");
        int pos1 = sc.nextInt();

        System.out.println("Enter position: ");
        int pos2 = sc.nextInt();

        int elementInsert1 = 100;

        for (int j = size; j < pos1; j--) {
            AgeArray[j] = AgeArray[j - 1];
            countershift++;
        }

        AgeArray[pos1] = elementInsert1;

        for (int i = 0; i < capacity; i++) {
            System.out.print(AgeArray[i] + " ");
        }

        System.out.println();

        for (int j = size; j < pos2; j--) {
            AgeArray[j] = AgeArray[j - 1];
            countershift++;
        }

        int elementInsert2 = 200;
        AgeArray[pos2] = elementInsert2;

        for (int i = 0; i < capacity; i++) {
            System.out.print(AgeArray[i] + " ");
        }

        System.out.println();
        System.out.println("Counter shift is : " + countershift);
    }
}
