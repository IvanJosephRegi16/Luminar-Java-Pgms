package program;
import java.util.Scanner;
public class ReverseNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number to reverse : ");
		int a = sc.nextInt();
		
		int reverse =0;
		
		while(a!=0)
		{
			int b = a%10;
			reverse = reverse * 10 + b;
			a = a/10;
			
		}
		System.out.println(reverse);
	}

}
