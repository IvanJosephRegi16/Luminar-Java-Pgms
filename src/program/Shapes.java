package program;

public class Shapes {

	public static void main(String[] args) {
		Shapes ob = new Shapes();
		int z = ob.square(4, 4);
		System.out.println(z);
		

	}
	
	public int square(int a, int b)
	{
		int c =  a*b;
		return c;
	}

}
