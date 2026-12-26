package javastring;

public class countvowels {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="hello world";
		int  count=0;
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
				count=count+1;
				
				
			}
			
			
		}
		System.out.println(count);
		

	}

}
