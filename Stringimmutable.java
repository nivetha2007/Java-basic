package Stringimu;

public class Stringimmutable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Hello";
		str=str.concat("world");
		System.out.println(str.charAt(3));
		System.out.println(str.substring(3));
		System.out.println(str.substring(0,6));
		System.out.println(str.indexOf('w'));
		String s="java,python,sql";
		String arr[]=s.split(",");
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}

	}

}
