package program;
import java.util.Scanner;

public class ArrPg4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int arraySize = sc.nextInt();
        sc.nextLine(); // consume leftover newline

        String arr[] = new String[arraySize];

        // Input words
        System.out.println("Enter the words: ");
        for(int i = 0; i < arraySize; i++) {
            arr[i] = sc.next();
        }

        // Print using for-each loop
        System.out.println("Array elements are:");
        for(String word : arr) {
            System.out.print(word + " ");
        }
    }
}
