package program;

import java.util.Scanner;

public class EvenOddSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many numbers want to enter: ");
        int n = sc.nextInt();

        int even = 0;
        int	odd = 0;

        System.out.println("Enter numbers:");
        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();

            if (num % 2 == 0)
                even += num;
            else
                odd += num;
        }

        System.out.println("Sum of even numbers = " + even);
        System.out.println("Sum of odd numbers = " + odd);
    }
}
