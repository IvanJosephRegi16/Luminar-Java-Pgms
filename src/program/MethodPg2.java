package program;

public class MethodPg2 {

	 public static void main(String[] args) {
	        MethodPg2 ob = new MethodPg2();
	        ob.add();
	        double division = ob.div(10,2);
	        int d = ob.sub(50, 30);
	        System.out.println(d);
	        System.out.println(division);
	    }

	    public int sub(int a, int b) {
	        int c = a - b;
	        return c;
	    }
	    
	    public void add() {
	        int a= 30 , b=20;
	    	int c = a + b;
	    	System.out.println(c);
	    }
	    
	    public double div(double a, double b)
	    {
	    	double c= a/b;
	    	return c;
	    }
	    
	}
