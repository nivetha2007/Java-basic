package javastring;

public class particularstring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String arr[]= {"apple","banana","cat"};
		String search="cat";
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==search) {
				System.out.print(arr[i]);
			}
		}

	}

}
