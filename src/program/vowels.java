package program;
import java.util.Scanner;
public class vowels {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String a = "Luminar Technolab"; 
        System.out.println("What you entered is: " + a);
        a = a.toLowerCase();            
        int count = 0;
        for (int i = 0; i < a.length(); i++) {
            char ch = a.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }
        System.out.println("total vowels = " + count);
    }
}
