package Stringimu;

public class stringbuffer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StringBuffer sb = new StringBuffer("Java");
		sb.append( " programming");
		sb.insert(4, " language");
		System.out.println(sb);
//without creating the object modifying the string;
	}

}
