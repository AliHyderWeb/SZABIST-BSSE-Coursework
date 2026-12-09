import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Rows: ");
        int rows = sc.nextInt();
        System.out.println("Enter Cols: ");
        int cols = sc.nextInt();
        int count = 0;
        String[][] twoDArray = new String[rows][cols];

        System.out.println("Enter (" + (rows * cols) + ") Elements: ");
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                twoDArray[r][c] = sc.next();
            }
        }

        System.out.println("Elements of two D array : ");
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                System.out.print(twoDArray[r][c] + " ");
                count++;
            }
            System.out.println();    
        }
        System.out.println("Count: " + count);
    }
}
