package javastring;

public class secondhighest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int marks[] = {85, 90, 45, 98, 65, 72};
	        int largest = Integer.MIN_VALUE;
	        int second = Integer.MIN_VALUE;
	        for(int i = 0; i < marks.length; i++) {
	            if(marks[i] > largest) {
	                second = largest;
	                largest = marks[i];
	            }
	            else if(marks[i] > second && marks[i] != largest) {
	                second = marks[i];
	            }
	        }

	        System.out.println("Highest: " + largest);
	        System.out.println("Second highest: " + second);
	    }

	}


