package program;

import java.util.Scanner;

public class AvgOfNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int sum = 0;

        System.out.println("Enter 10 numbers:");
        for (int i = 1; i <= 10; i++) {
            System.out.print("Number " + i + ": ");
            int num = sc.nextInt();
            sum += num;
        }

        double average = sum / 10.0;
        System.out.println("Average of 10 numbers = " + average);
    }
}
