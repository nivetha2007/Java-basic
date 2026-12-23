package Stringimu;
import java.util.*;

public class removebracket {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.println("Enter a expression:");
        String s = sc.nextLine();
        String result = s.replaceAll("[(){}\\[\\]]","");
        System.out.println("Result:"+result);


	}

}
