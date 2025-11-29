package program;

public class Program5 {

	public static void main(String[] args) {
		
		System.out.println("Arithametic Operators: ");
		int a= 20;
		int b= 5;
		System.out.println("Add= "+(a+b));
		System.out.println("Sub= "+(a-b));
		System.out.println("Div= "+(a/b));
		System.out.println("Rem= "+(a%b));
		
		System.out.println("Assignment Operator");
		int c=a;
		System.out.println(c);
		
		System.out.println("Relational Operator");
		int d=50;
		int e=70;
		System.out.println("d==e"+(d==e));
		System.out.println("d!=e"+(d!=e));
		System.out.println("d>=e"+(d>=e));
		System.out.println("d<=e"+(d<=e));
		System.out.println("d<e"+(d<e));
		System.out.println("d>e"+(d>e));
		
		
		System.out.println("-----------------Logical Operator--------------------");
		
		
		int f=100;
		int g=200;
		
		System.out.println((f==100) && (g==200));
		System.out.println((f==1000) && (g==200));
		System.out.println((f==1000) || (g==200));
		System.out.println(!(f==1000));
		
		
		System.out.println("-----------------Unary Operator--------------------");
		
		
		int h = 499;
		int i = h++;
		int j = h--;
		int k = ++h;
		int l = --h;
		System.out.println("POST - Increment = "+i);
		System.out.println("POST - Decrement = "+j);
		System.out.println("PRE - Increment = "+k);
		System.out.println("PRE - Decrement = "+l);
	}

}
