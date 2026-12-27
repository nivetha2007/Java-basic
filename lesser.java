package javastring;

public class lesser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int marks[] = {85, 90, 25, 98, 30, 72};
        int count = 0;
        for(int i= 0; i < marks.length; i++) {
            if(marks[i] < 35) {
                count++;
            }
        }
        System.out.println("Failed students: " + count);
    }

	}


