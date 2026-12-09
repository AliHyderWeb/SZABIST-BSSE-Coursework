 public class Main {
    public static void main(String[] args) {

        int Array[] = {1, 2, 3, 4, 5};    

        int low = 0;
        int high = Array.length - 1;
        int targetvalue = 4;
        int counter = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            counter++;

            if (targetvalue > Array[mid]) {
                low = mid + 1;          
            } else if (targetvalue < Array[mid]) {
                high = mid - 1;          
            } else {
                System.out.println("Value found at index " + mid);
                System.out.println("Steps = " + counter);
                return;
            }
        }

        System.out.println("Target value not found");
        System.out.println("Steps = " + counter);
    }
}
