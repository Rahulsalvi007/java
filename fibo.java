import java.util.*;
class fibo
{
	int a=0,b=1,c,n,i;
	Scanner sc=new Scanner(System.in);
	void input()
	{
		System.out.print("Enter A Numnber");
		n=sc.nextInt();
		
	}
	void fibonicc()
	{
		System.out.println(a);
		System.out.println(b);
		for(i=1;i<=n-2;i++)
		{
			c=a+b;
			System.out.println(c);
			a=b;
			b=c;
		}
	}
	public static void main(String arg[])
	{
		fibo f=new fibo();
		f.input();
		f.fibonicc();
	}
}