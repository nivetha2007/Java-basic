package javastring;

public class highestmark {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int marks[] = {85, 90, 45, 98, 65, 72};
        int highest = marks[0];
        int lowest = marks[0];
        for(int i= 1; i< marks.length; i++) {
            if(marks[i] > highest) {
                highest = marks[i];
            }
            if(marks[i] < lowest) {
                lowest = marks[i];
            }
        }

        System.out.println("Highest marks: " + highest);
        System.out.println("Lowest marks: " + lowest);
    }

	}


