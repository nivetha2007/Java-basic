package methods;
class student{
	String name;
	int rollno;
	int marks;

void display() {
	System.out.println("Name:"+name);
	System.out.println("Rollno:"+rollno);
	System.out.println("Marks:"+marks);
	
}
public class studetails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		student s1=new student();
		s1.name="Sangu";
		s1.rollno=02;
		s1.marks=98;
		s1.display();
		s1.display();
		s1.display();
		
		
		

	}

}
