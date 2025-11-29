package program;
import java.util.Scanner;

public class ArrPg3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Get array size
        System.out.print("Enter array size: ");
        int arraySize = sc.nextInt();
        

        // 2. Create a String array
        String arr[] = new String[arraySize];

        // 3. Input words
        System.out.println("Enter the words: ");
        for(int i = 0; i < arraySize; i++) {
            arr[i] = sc.next(); // use sc.next() for single words
        }

        // 4. Print array elements
        System.out.println("Array elements are: ");
        for(int i = 0; i < arraySize; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
