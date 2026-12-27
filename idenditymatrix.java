package twoDArrays;

public class idenditymatrix {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int arr[][] = {
		            {1, 0, 0},
		            {0, 1, 0},
		            {0, 0, 1}
		        };

		        boolean identity = true;
		        if(arr.length != arr[0].length) {
		            identity = false;
		        }
		        else {
		            for(int i=0;i<arr.length; i++) {
		                for(int j=0;j < arr[i].length; j++) {
		                    if(i==j && arr[i][j] != 1) {
		                        identity = false;
		                    }
		                    else if(i != j && arr[i][j] != 0) {
		                        identity = false;
		                    }
		                }
		            }
		        }

		        if(identity) {
		            System.out.println("Identity Matrix");
		        }
		        else {
		            System.out.println("Not an Identity Matrix");
		        }
		    }

	}


