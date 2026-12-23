package Stringimu;
import java.util.*;


public class removedigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String s = sc.nextLine();
        String result=s.replaceAll("[^a-zA-Z]", " ");
        System.out.println(result);


	}

}
