package methods;
class Student {
    String name;
    int rollNo;
    double marks;
    Student() {
        name = "Unknown";
        rollNo = 0;
        marks = 0;
    }
    Student(String n, int r) {
        name = n;
        rollNo = r;
    }
    Student(String n, int r, double m) {
        name = n;
        rollNo = r;
        marks = m;
    }
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Marks: " + marks);
        System.out.println("----------------");
    }
}
public class threecons {
    public static void main(String[] args) {
        Student s1=new Student();
        Student s2=new Student("Nivetha", 101);
        Student s3=new Student("Priya", 102, 95.5);
        s1.display();
        s2.display();
        s3.display();
    }
}
