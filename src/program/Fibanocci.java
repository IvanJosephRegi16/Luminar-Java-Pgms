package program;
import java.util.Scanner;
public class Fibanocci {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int a=0;
		int b=1;
		
		System.out.println("Total count of Fibanocci number you want to display: ");
		int c= sc.nextInt();
		
		for(int i=0;i<=c;i++)
		{
			System.out.print(a + " ");
			int d= a+b;
			a=b;
			b=d;
		}

	}

}
