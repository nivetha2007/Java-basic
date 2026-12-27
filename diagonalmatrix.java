package twoDArrays;

public class diagonalmatrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[][] = {
	            {5, 0, 0},
	            {0, 8, 0},
	            {0, 0, 3}
	        };
	        boolean diagonal = true;
	        if(arr.length != arr[0].length) {
	            diagonal = false;
	        }
	        else {
	            for(int i = 0; i < arr.length; i++) {
	                for(int j = 0; j < arr[i].length; j++) {
	                    if(i != j && arr[i][j] != 0) {
	                        diagonal = false;
	                    }
	                }
	            }
	        }
	        if(diagonal) {
	            System.out.println("Diagonal Matrix");
	        }
	        else {
	            System.out.println("Not a Diagonal Matrix");
	        }
	    }
}

	


