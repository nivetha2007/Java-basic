package Stringimu;
import java.util.*;

public class stringpalidrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 System.out.println("Enter a string:");
		    String str = sc.nextLine();
		    String rev = "";

		    for (int i = str.length() - 1; i >= 0; i--) {
		        rev = rev + str.charAt(i);
		    }

		    if (str.equalsIgnoreCase(rev)) {
		        System.out.println("Palindrome");
		    } else {
		        System.out.println("Not Palindrome");
		    }

	}

}
