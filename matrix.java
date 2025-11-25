import java.util.*;
class matrix
{
	int a[][],i,j;
	Scanner sc=new Scanner(System.in);
	void input()
	{
		System.out.print("Enter Size Row");
		int r=sc.nextInt();
		
		System.out.print("Enter Size Colums");
		int c=sc.nextInt();
		
		a=new int[r][c];
		
		for(i=0;i<a.length;i++)
		{
			for(j=0;j<a[i].length;j++)
			{
				System.out.print("Enter Element");
				a[i][j]=sc.nextInt();
			}
		}
	}
	void display()
	{
		System.out.print("Entered Elemets Is\n ");
		for(i=0;i<a.length;i++)
		{
			for(j=0;j<a[i].length;j++)
			{
				System.out.print("\t"+a[i][j]);
			}
			System.out.print("\n");
		}
	}
	public static void main(String arg[])
	{
		matrix m=new matrix();
		m.input();
		m.display();
	}
}