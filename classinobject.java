package methods;
class car{
	String colour="Red";
	int speed=0;
	void accelerate() {
		speed=speed+20;
	}
	void display() {
		System.out.println("colour"+colour);
		System.out.println("speed"+speed);
		
	}
	
}

public class classinobject {

	public static void main(String[] args) {
		car c1=new car();
		car c2=new car();
		c1.display();
		c1.accelerate();
		
		

	}

}
