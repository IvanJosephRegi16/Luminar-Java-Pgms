package program;
import java.util.Scanner;
public class ScannerStringPg {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter first name : ");
		String FirstName=sc.next();
		System.out.println("Enter Second Name : ");
		String SecondName=sc.next();
		String FullName= FirstName+SecondName;
		System.out.print("Full Name =  : "+FullName);
		
		System.out.print("Enter a string : ");
		char c1 = sc.next().charAt(0);
		System.out.println(c1);

	}

}
