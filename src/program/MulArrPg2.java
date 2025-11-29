package program;

import java.util.Scanner;

public class MulArrPg2 {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the numbers to find the sum: ");
		int a=sc.nextInt();
		int sum = 0;
		for(int i=0;i<=a+1;i++)
		{
			sum = sum+i;
			
			
		}
		System.out.println("total sum is" +sum);

	}

}
 