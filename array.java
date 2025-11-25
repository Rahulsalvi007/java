import java.util.*;
class array
{
	int array[],i;
	
	void input()
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Array Size");
		int n=sc.nextInt();
		array=new int[n];
		
		System.out.print("Enter Element In Array");
		for(i=0;i<array.length;i++)
		{
			array[i]=sc.nextInt();
		}
	}
	void output()
	{
		System.out.println("Array Element is=");
		for(i=0;i<array.length;i++)
		{
			System.out.println(array[i]);
		}
	}
	public static void main(String arg[])
	{
		array a=new array();
		a.input();
		a.output();
	}
}