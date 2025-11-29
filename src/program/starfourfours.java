//package program;
//
//public class starfourfours {
//
//	public static void main(String[] args) {
//		for(int i=0;i<=4;i++) {
//			for(int j=0;j<=4;j++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
//	}
//			
//}



package program;

public class starfourfours {

	public static void main(String[] args) {
		int num =0;
		for(int i=0;i<=4;i++) {
			for(int j=0;j<=i;j++) {
				System.out.print(num);
				num ++;
			}
			System.out.println();
		}
	}
			
}