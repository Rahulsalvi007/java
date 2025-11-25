import java.util.*;
class fact
{
	int facto=1,n,i;
	Scanner sc=new Scanner(System.in);
	
	void input()
	{
		System.out.print("Enter a number");
		n=sc.nextInt();
	}
	void process()
	{
		for(i=1;i<=n;i++)
		{
			facto=facto*i;
		}
	}
	void display()
	{
		System.out.println(+n+"=Factorial is="+facto);
	}
	public static void main(String arg[])
	{
		fact f=new fact();
		f.input();
		f.process();
		f.display();
	}
}