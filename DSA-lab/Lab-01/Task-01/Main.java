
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
        int pos = sc.nextInt();

        int elementInsert = 100;

        for (int j = size; j < pos; j--) {
            AgeArray[j] = AgeArray[j - 1];
            countershift++;
        }

        AgeArray[pos] = elementInsert;

        System.out.println("ARRAY STRUCTURE : ");

        for (int i = 0; i < capacity; i++) {
            System.out.print(AgeArray[i] + " ");
        }

        System.out.println();
        System.out.println("Counter shift is : " + countershift);
    }
}
