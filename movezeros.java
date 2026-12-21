package Array1;
import java.util.*;

public class movezeros {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,0,3,0,4,5};
		int index=0;
		for(int i=0;i<arr.length;i++){
			if(arr[i]!=0) {
				arr[index]=arr[i];
				index=index+1;
				
				
			}
			
			
		}
		while(index<arr.length) {
			arr[index]=0;
			index++;
		}
		System.out.println(Arrays.toString(arr));

	}
	
}
