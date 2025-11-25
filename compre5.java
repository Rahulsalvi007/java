import java.util.*;
class compre5
{
	int a,b,c,d,e;
	Scanner sc=new Scanner(System.in);
	
	void input()
	{
		System.out.print("Enter First Value");
		a=sc.nextInt();
		
		System.out.print("Enter Second Value");
		b=sc.nextInt();
		
		System.out.print("Enter Third Value");
		c=sc.nextInt();
		
		System.out.print("Enter Fourth Value");
		d=sc.nextInt();
		
		System.out.print("Enter Fifth Value");
		e=sc.nextInt();
	}
	
	void display()
	{
		if(a>b && a>c && a>d && a>e)
		{
			System.out.println(+a+ "is greater Than All");
		}
		else if(b>a && b>c && b>d && b>e)
		{
			System.out.println(+b+"is greater Than All");
		}
		else if(c>a && c>b && c>d && c>e)
		{
			System.out.println(+c+"is greater Than All");
		}
		else if(d>a && d>b && d>c && d>e)
		{
			System.out.println(+d+"is greater Than All");			
		}
		else 
		{
			System.out.println(+e+"is greater Than All");
			
		}
	}
	public static void main(String arg[])
	{
		compre5 d=new compre5();
		d.input();
		d.display();
	}
}