package twoDArrays;

public class boundary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[][] = {
	            {1, 2, 3},
	            {4, 5, 6},
	            {7, 8, 9}
	        };

	        int sum = 0;
	        for(int i= 0;i<arr.length; i++) {
	            for(int j=0;j<arr[i].length; j++) {
	                if(i == 0||j == 0 ||
	                   i==arr.length - 1 ||
	                   j==arr[i].length - 1) {
	                    sum = sum + arr[i][j];
	                }
	            }
	        }

	        System.out.println("Boundary sum: " + sum);
	    }
	}

	


