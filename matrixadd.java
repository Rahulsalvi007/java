import java.util.*;
class matrixadd
{
	int a[][],b[][],c[][],i,j;
	Scanner sc=new Scanner (System.in);
	
	void input()
	{
		System.out.print("Enter Row Size=");
		int r=sc.nextInt();
		
		System.out.print("Enter Size Colum=");
		int cl=sc.nextInt();
		
		a=new int[r][cl];
		b=new int[r][cl];
		c=new int[r][cl];
		
		for(i=0;i<a.length;i++)
		{
			for(j=0;j<a[i].length;j++)
			{
				System.out.print("Enter First Matrix Number=");
				a[i][j]=sc.nextInt();
			}
		}
		
		for(i=0;i<a.length;i++)
		{
			for(j=0;j<b[i].length;j++)
			{
				System.out.print("Enter Second Matrix Number=");				
				b[i][j]=sc.nextInt();
			}
		}
	}
	
	void sum()
	{
		
		for(i=0;i<a.length;i++)
		{
			for(j=0;j<b[i].length;j++)
			{
				c[i][j]=a[i][j]+b[i][j];
			}
		}
	}
	void display()
	{
		System.out.println("Addition is =\n");
		for(i=0;i<a.length;i++)
		{
			for(j=0;j<a[i].length;j++)
			{
				System.out.print(c[i][j]+"\t");
			}
			System.out.print("\n");
		}
	}
	
	public static void main(String arg[])
	{
		matrixadd ma=new matrixadd();
		ma.input();
		ma.sum();
		ma.display();
	}
}