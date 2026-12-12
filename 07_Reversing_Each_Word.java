//With out taking input from the user
public class Demo{
	public static void main(String[] args) {
		String str = "Java is fun";
		String[] arr = str.split(" ");
		
		for (String s:arr) 
		{
			for(int i = s.length()-1;i>=0;i--) 
		{
			System.out.print(s.charAt(i));
			
		}
			System.out.print(" ");
			
		}
		sc.close();
	}
}



//Taking input from the user
import java.util.Scanner;

public class Demo{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string:");
		String str = sc.nextLine();
		String[] arr = str.split(" ");
	
		for(String s : arr)
		{
			for(int i= s.length()-1;i>=0;i--)
			{
				System.out.print(s.charAt(i));
			}
			System.out.print(" ");
		}
		sc.close();
	}
}
