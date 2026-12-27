package javastring;

public class average {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int marks[] = {85, 90, 45, 98, 65, 72};
        int sum = 0;
        for(int i = 0; i< marks.length; i++) {
            sum = sum + marks[i];
        }
        double average = sum / marks.length;
        System.out.println("Total: " + sum);
        System.out.println("Average: " + average);
    }

	}


