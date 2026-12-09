import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] array = new int[5];
        array[0] = 40;
        array[1] = 32;
        array[2] = 46;
        array[3] = 15;
        array[4] = 8;

        int counter = 0;
        int flag = 0;

        System.out.println("Enter Value to find: ");
        int value = sc.nextInt();

        for (int i = 0; i < array.length; i++) {
            counter++;
            if (value == array[i]) {
                System.out.println("Value Found at index " + i);
                flag = 1;
                break;    
            }
        }
        System.out.println("Counter = " + counter);

        if (flag == 0) {
            System.out.println("Value not found");
        }
    }
}
