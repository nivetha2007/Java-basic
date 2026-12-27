package javastring;

public class ascending {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int marks[] = {85, 90, 45, 98, 65, 72};
        for(int i =0; i< marks.length; i++) {
            for(int j = i + 1; j < marks.length; j++) {
                if(marks[i] > marks[j]) {
                    int temp = marks[i];
                    marks[i] = marks[j];
                    marks[j] = temp;
                }
            }
        }
        System.out.println("Ascending order:");
        for(int i = 0; i < marks.length; i++) {
            System.out.print(marks[i] + " ");
        }
    }

	}


