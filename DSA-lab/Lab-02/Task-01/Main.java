import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        int row = 2;
        int col = 3;
        int[][] twoDarray = new int[row][col];

        System.out.println("Enter Elements (" + (row * col) + ") :");
        for (int r = 0; r < row; r++) {
            for (int c = 0; c < col; c++) {
                twoDarray[r][c] = Sc.nextInt();
            }
        }

        System.out.println("Elements of two D array : ");
        for (int r = 0; r < row; r++) {
            for (int c = 0; c < col; c++) {
                System.out.print(twoDarray[r][c] + " ");
            }
            System.out.println();    
        }
    }
}
