class Student{

//private variables
private String name;
private int age;

//Setter method
public void setName(String name){
  this.name = name;
}
public void setAge(int age){
  this.age = age;
}

//Getter method
public String getName(){
  return name;
}
public int getAge(){
  return age;
}
}
public class Main{
  public static void main(String[] args){
    Student s1 = new Student();
    s1.setName("Naveen");
    s1.setAge(23);
    System.out.println(s1.getName());
    System.out.println(s1.getAge());
  }
}
