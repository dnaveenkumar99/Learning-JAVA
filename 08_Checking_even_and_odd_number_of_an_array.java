//Using enhanced for loop
public class Main{
	public static void main(String[]args) {
		int a[]= {1,2,3,4,5,6,7,8,9,10};
		
	  System.out.println("Even numbers in array......");
	  for(int value:a)
	  {
		  if(value % 2 == 0)
			  System.out.println(value);
	  }
	  
	  System.out.println("Odd numbers in array......");
	  for(int value:a)
	  {
		  if(value % 2 != 0)
			  System.out.println(value);
	  }
		
	}
}


//Without taking the input from the user
public class Main{
	public static void main(String[]args) {
		int a[]= {1,2,3,4,5,6,7,8,9,10};
		
		System.out.println("Even numbers in the array are.....");
		for(int i=0; i<a.length;i++) 
		{
			if(a[i]%2 == 0)
			System.out.println(a[i]);
		}
		
		System.out.println("Odd numbes in the array are......");
		for(int i = 0;i<a.length;i++)
		{
			if(a[i]%2 != 0 )
			System.out.println(a[i]);
		}
		
	}
}



//Taking input from the user
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of the array:");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter the array elements:");

        for(int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("Even numbers in the array are:");

        for(int i = 0; i < a.length; i++) {
            if(a[i] % 2 == 0) {
                System.out.println(a[i]);
            }
        }

        System.out.println("Odd numbers in the array are:");

        for(int i = 0; i < a.length; i++) {
            if(a[i] % 2 != 0) {
                System.out.println(a[i]);
            }
        }

        sc.close();
    }
}
