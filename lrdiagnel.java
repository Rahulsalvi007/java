import java.util.*;
class lrdiagnel
{
	int a[][],i,j,s1,s2;
	Scanner sc=new Scanner(System.in);
	
	void input()
	{
		System.out.print("Entyer Row Size");
		int r=sc.nextInt();
		System.out.print("Enter Colum Size");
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
					if(i==j)
					{
						s1=s1+a[i][j];
					}
					if(i+j==2)
					{
						s2=s2+a[i][j];
					}
				}
			}
		}
		void display()
		{
			for(i=0;i<a.length;i++)
			{
				for(j=0;j<a[i].length;j++)
				{
					System.out.print(a[i][j]+"\t");
				}
			System.out.print("\n");
			}
			System.out.println	("left Sum is="+s1);
			System.out.println("Right Sum is="+s2);
		}
		public static void main(String arg[])
		{
			lrdiagnel lr=new lrdiagnel();
			lr.input();
			lr.sum();
			lr.display();
			
		}
	}
	
