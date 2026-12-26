package javastring;

public class duplicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String arr[]= {"apple","banana","apple","cat"};
		int n=arr.length;
		for(int i=0;i<n;i++) {
			for(int j=i+1;j<n;j++) {
				if(arr[i]==arr[j]) {
					System.out.print(arr[i]);
				}
			}
		}

	}

}
