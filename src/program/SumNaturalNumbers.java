package program;
import java.util.Scanner;
public class SumNaturalNumbers {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int a= 0;
		for(int i=0;i<10;i++)
		{
			a=i+a;
		}
		System.out.println(a);

	}

}
