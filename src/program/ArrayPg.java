package program;
import java.util.Scanner;

public class ArrayPg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int pn=0;
        int nn=0;
        int zero=0;

        // Ask user for array size
        System.out.println("Enter array size: ");
        int arraySize = sc.nextInt();

        // Create an array of given size
        int arr[] = new int[arraySize];

        // Ask user to enter array elements
        System.out.println("Enter the numbers: ");
        for(int i = 0; i < arraySize; i++) {
            arr[i] = sc.nextInt();
            if(arr[i]>0) {
            	pn++;
            }
            else if(arr[i]<0)
            {
            	nn++;
            }
            else
            {
            	zero++;
            }
        
        }
        System.out.println(pn);
        System.out.println(nn);
        System.out.println(zero);

    }
}
