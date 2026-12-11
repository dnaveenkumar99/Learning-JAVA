//Without using scanner method
public class Demo{
	public static void main(String[] args) {
		String str="ABCD";
		String rev="";
		int len=str.length();
		
		for(int i=len-1;i>=0;i--) {
			rev=rev+str.charAt(i);
			
		}
		System.out.println("Reverse string is "+rev);
	}
}

//Using scanner method
import java.util.Scanner;

public class Main{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string:");
		String rev = "";
		String str= sc.nextLine();
		
		for(int i= str.length()-1;i>=0;i--) {
			rev= rev + str.charAt(i);
		}
		System.out.println(rev);
		sc.close();
	}
}
