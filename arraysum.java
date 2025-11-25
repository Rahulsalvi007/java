import java.util.*;
class arraysum
{
	int a[],b[],c[],i;
	Scanner sc=new Scanner(System.in);
	void Input()
	{
		System.out.print("Enter The Size of  Array");
		int n=sc.nextInt();
		a=new int[n];
		b=new int[n];
		c=new int[n];
		
		System.out.print("Enter First Array Elements");
		for(i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.print("Enter Second Array Element");
		for(i=0;i<b.length;i++)
		{
			b[i]=sc.nextInt();
		}
	}
	void sum()
	{
		for(i=0;i<c.length;i++)
		{
			c[i]=a[i]+b[i];
		}
	}
	void Display()
	{
		System.out.println("Sum Of Array");
		for(i=0;i<c.length;i++)
		{
		System.out.println(c[i]);
		}
	}
	public static void main(String arg[])
	{
		arraysum sum=new arraysum();
		sum.Input();
		sum.sum();
		sum.Display();
	}
}