import java.util.*;
class array2
{
	public static void main(String arg[])
	{
		Scanner sc=new Scanner(System.in);
		int arr[],size,i,n;
		System.out.print("Enter Size of Array =");
		size=sc.nextInt();
		arr=new int[size];
		try
		{
			for(i=0;i<=size;i++)
			{
				System.out.println("Enter Elements In Array");
				arr[i]=sc.nextInt();
			}
			System.out.println("Array Elements Are= ");
			for(i=0;i<size;i++)
			{
			System.out.println(arr[i]);
			}
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("Array Size max");			
		}
	}
}