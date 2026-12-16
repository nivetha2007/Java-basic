package Prog1;
import java.util.*;

public class Uper {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        char ch = sc.next().charAt(0);

        if (ch >= 'A' && ch <= 'Z') {
            System.out.println("Uppercase");
        }
        else if (ch >= 'a' && ch <= 'z') {
            System.out.println("Lowercase");
        }
        else {
            System.out.println("Not an alphabet");
        }
    }

	}


