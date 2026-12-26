package javastring;

public class stringmorethan5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String arr[]= {"apple","cat","banana","watermellon"};
		for(int i=0;i<arr.length;i++) {
			if(arr[i].length()>5) {
				System.out.println(arr[i]);
			}
		}

	}

}
