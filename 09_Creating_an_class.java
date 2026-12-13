//Creation of class without constructor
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


//Craetion of class with constructor
class Student{
	//Attributes
	String name;
	int age;
	
	//Constructor(to initialize objects)
	Student(String studentName,int studentAge ){
		name = studentName;
		age = studentAge;
	}
	
	//Method
	void displayInfo() {
		System.out.println("Student Name:" + name + " ,Age"+age);
	}
}

public class Main{
	public static void main(String[] args) {
		Student s1 = new Student("John",20);//object creation with values
		s1.displayInfo();
	}
}
