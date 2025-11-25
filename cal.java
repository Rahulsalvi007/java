import java.util.*;

class cal
{
	public static void main(String arg[])
	{
		int a,b,c;
		Scanner sc = new Scanner(System.in);
		
		System.out.println(" enetr First value");
		a=sc.nextInt();
		
		System.out.println("Enter Second Value");
		b=sc.nextInt();
		
		c=a+b;
		System.out.println("Addition is"+c);
		c=a-b;
		System.out.println("Subtraction is"+c);
		c=a*b;
		System.out.println("Multiplay is"+c);
		c=b/a;
		System.out.println("Division is"+c);
			
				
	}
}