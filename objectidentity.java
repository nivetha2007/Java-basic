package methods;
class Student{
	int id;
	String name;
	Student(int i,String n){
		id=i;
		name=n;
	}
	void display() {
		System.out.println("ID:"+id);
		System.out.println("Name:"+name);
		
	}
}

public class objectidentity {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1=new Student(101,"Arun");
		Student s2=new Student(102,"Anu");
		s1.display();
		s2.display();
		
	

	}

}
