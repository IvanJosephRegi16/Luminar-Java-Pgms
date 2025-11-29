package program;

import java.util.Scanner;
public class Muliply1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the Number which need to list the Multiplication Table : ");
		int a = sc.nextInt();
		
		for(int i=0;i<10;i++)
		{
			System.out.println(a*i);
		}

	}

}
