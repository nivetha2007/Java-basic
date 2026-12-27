package Stringimu;
import java.util.*;
public class email {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

	    System.out.println("Enter your email address:");
	    String email = sc.nextLine();

	    if (email.matches("[[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")) {
	        System.out.println("Valid email");
	    } else {
	        System.out.println("Invalid email");
	    }

	}

}
