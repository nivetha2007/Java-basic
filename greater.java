package javastring;

public class greater {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int marks[] = {85, 90, 45, 98, 65, 72};
        int count = 0;
        for(int i = 0; i < marks.length; i++) {
            if(marks[i] > 50) {
                count++;
            }
        }
        System.out.println("Students above 50: " + count);
    }

	}


