//Defining a class
class Car{
	String Brand;
	int speed;
	
	void display() {
		System.out.println("Car brand is :" + Brand+"Car speed is:"+speed);
	}
}

public class Main{
	public static void main(String[] args) {
		Car mycar = new Car();
		mycar.Brand="Toyota";
		mycar.speed=120;
		mycar.display();
	}
}
