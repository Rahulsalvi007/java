import java.util.*;
class matrixsum
{
	int a[][],i,j,sum;
	Scanner sc=new Scanner(System.in);
	
	void input()
	{
		System.out.print("Enter Row");
		int r=sc.nextInt();
		
		System.out.print("Enter Colum");
		int c=sc.nextInt();
		
		a=new int[r][c];
		
		for(i=0;i<a.length;i++)
		{
			for(j=0;j<a[i].length;j++)
			{
				a[i][j]=sc.nextInt();
			}
		}
	}
	void sum()
	{
		for(i=0;i<a.length;i++)
		{
			for(j=0;j<a[i].length;j++)
			{
				sum=sum+a[i][j];
			}
		}
	}
	void display()
	{
		System.out.println("Matrix Sum iS ="+sum);
	}
	public static void main(String arg[])
	{
		matrixsum ms=new matrixsum();
		
			ms.input();
			ms.sum();
			ms.display();
	
	}	
}
