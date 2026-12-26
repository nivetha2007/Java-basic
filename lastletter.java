package javastring;

public class lastletter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String arr[]= {"banana","cat","watermelon","apple"};
		String longest=arr[0];
		String shortest=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i].length()>longest.length()) {
				longest=arr[i];
			}
			if(arr[i].length()<shortest.length()) {
				shortest=arr[i];
			}
			
		}
		System.out.println(longest);
		System.out.println(shortest);
		

	}

}
