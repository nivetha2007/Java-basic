package Stringimu;
import java.util.*;
public class pangarm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			Scanner sc = new Scanner(System.in);
			System.out.println("enter the sentence");
			String s = sc.nextLine();
			s=s.toLowerCase();
			boolean pangram=true;
			for(char ch='a';ch<='z';ch++) {
				if(s.indexOf(ch)==-1) {
					pangram=false;
					break;
				}
			}
			if(pangram) {
				System.out.println("Pangram");
			}else {
				System.out.println("Not pangram");
			}
			

	}
}





//The quick brown fox jumps over the lazy dog;
//All 26 char must be in sentence;