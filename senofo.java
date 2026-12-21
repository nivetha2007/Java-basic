package Array1;
import java.util.*;

public class senofo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {10,50,60,80,30};
		int max=arr[0];
		for (int i=1;i<=arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
		
			}
			
		}
		System.out.println("Max"+max);

	}

}
