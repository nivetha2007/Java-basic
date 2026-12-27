package Stringimu;
import java.util.*;

public class tauglechar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println();
		String s=sc.nextLine();
		String result="";
		for (int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(Character.isUpperCase(ch)) {
				result=result+Character.toUpperCase(ch);
			
			}else {
				result=result+ch;
			}
		}
		System.out.println("Toggle String"+result);

	}

}
