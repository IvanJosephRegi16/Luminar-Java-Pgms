package program;

import java.util.Scanner;

public class PrimenumberCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        boolean Prime = true;

        if (num <= 1) {
            Prime = false;
        } else {
            for (int i = 2; i <= num / 2; i++) {
                if (num % i == 0) {
                    Prime = false;
                    break;
                }
            }
        }

        if (Prime)
            System.out.println(num + " a Prime number.");
        else
            System.out.println(num + " not a Prime number.");
        
    }
}

