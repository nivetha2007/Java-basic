package Stringimu;
import java.util.*;

public class validnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
	    System.out.println("Enter your phone number:");
	    String phone = sc.nextLine();
	    if (phone.matches("[0-9]{10}")) {
	        System.out.println("Valid phone number");
	    } else {
	        System.out.println("Invalid phone number");
	    }

	}

}
