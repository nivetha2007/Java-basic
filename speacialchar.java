package Stringimu;

public class speacialchar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Hello@123#java!";
		String result=s.replaceAll("[^a-zA-Z0-9]","");
		System.out.println(result);

	}

}
