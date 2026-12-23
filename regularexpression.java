package Stringimu;
import java.util.regex.*;

import java.util.regex.Pattern;

public class regularexpression {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="hello123";
		Pattern p=Pattern.compile("[0-9]+");
		Matcher m=p.matcher(s);//searching
		if(m.find()) {
			System.out.println("Number found"+m.group());
		}
		
	}

}
