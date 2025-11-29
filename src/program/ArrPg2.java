package program;
import java.util.Scanner;

public class ArrPg2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Ask user for array size
        System.out.println("Enter array size: ");
        int arraySize = sc.nextInt();

        // Create an array of given size
        int arr[] = new int[arraySize];

        // Ask user to enter array elementsS
        System.out.println("Enter the words: ");
        for(char i = 0; i < arraySize; i++) {
            arr[i] = sc.nextInt();
        }

        // Print the array elements
        System.out.println("Array elements are: ");
        for(char i = 0; i < arraySize; i++) {
            System.out.print(arr[i] + " ");
        }


    }
}
