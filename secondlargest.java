package Array1;
import java.util.*;

public class secondlargest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int arr[]= {10,20,50,60,70};
		int largest=arr[0];
		int sec_largest=arr[0];
		for(int i=1;i<arr.length;i++) {
			if (arr[i]>largest) {
				sec_largest=largest;
				largest=arr[i];
			
				
			}else if(arr[i]>sec_largest && arr[i]!=largest) {
				sec_largest=arr[i];
				
			}
		}
		System.out.println("second"+sec_largest);
			
		

	}

}
