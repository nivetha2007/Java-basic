package Stringimu;
import java.util.Scanner;

public class validpass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
		    System.out.println("Enter your password:");
		    String password = sc.nextLine();
		    if (password.matches("(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[@#$%&*!]).{8,}")) {
		        System.out.println("Valid Password");
		    } else {
		        System.out.println("Invalid Password");
		    }
		    //?= atleast onecondition should satisfy and . mean many times and *many values
		    
		

	}

}
