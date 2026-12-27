package Stringimu;
import java.util.*;

public class capitalize {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String s = sc.nextLine();
        String result = "";
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (i == 0 || i == s.length() - 1) {
                result = result + Character.toUpperCase(ch);
            }
            else {
                result = result + ch;
            }
        }
        System.out.println("Result:"+result);

	}

}
