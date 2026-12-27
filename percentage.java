package javastring;

public class percentage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int marks[] = {85, 90, 45, 98, 65, 72};
        int count = 0;
        for(int i = 0; i < marks.length; i++) {
            if(marks[i] > 75) {
                count++;
            }
        }
        double percentage = (double)count / marks.length * 100;
        System.out.println("Students above 75: " + count);
        System.out.println("Percentage: " + percentage);

	}

}
