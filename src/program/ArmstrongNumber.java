package program;

import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a 3-digit number: ");
        int num = sc.nextInt();

        int a = num;
        int sum = 0;

        while (num != 0) {
            int digit = num % 10;
            sum += (digit * digit * digit);
            num = num / 10;
        }

        if (sum == a)
            System.out.println(a + " is Armstrong number.");
        else
            System.out.println(a + " is not an Armstrong number.");
    }
}
