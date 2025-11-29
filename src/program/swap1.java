//package program;
//
//public class swap1 {
//
//	public static void main(String[] args) {
//		
//		System.out.println("Swapping");
//		
//		System.out.println("a=20");
//		System.out.println("b=30");
//		
//		int a=20;
//		int b=30;
//		int c;
//		
//		c=a;
//		a=b;
//		b=c;
//		
//		System.out.println("a= "+a);
//		System.out.println("b= "+b);
//	}
//
//}



package program;

public class swap1 {

	public static void main(String[] args) {
		
		System.out.println("Swapping");
		
		
		int a=20;
		int b=30;
		
		System.out.println("a= "+a);
		System.out.println("b= "+b);
		
		a=a+b;
		b=a-b;
		a=a-b;
		
		System.out.println("a= "+a);
		System.out.println("b= "+b);
	}

}


