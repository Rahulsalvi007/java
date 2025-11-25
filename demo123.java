class demo12 extends Thread
{
	int i;
	public void run()
	{
			System.out.println("class demo1");
		
		for(i=1;i<5;i++)
		{
			System.out.println(i);
		}
	}
}
	class demo1234 extends Thread
{
	int i;
	public void run()
	{
			System.out.println("class demo2");
		
		for(i=1;i<5;i++)
		{
			System.out.println(i);
		}
	}
}
class demo12345 extends Thread
{
	int i;
	public void run()
	{
			System.out.println("class demo3");
		
		for(i=1;i<5;i++)
		{
			System.out.println(i);
		}
	}
}
class demo126 extends Thread
{
	int i;
	public void run()
	{
			System.out.println("class demo4");
		
		for(i=1;i<5;i++)
		{
			System.out.println(i);
		}
	}
}

class demo123 extends Thread
{	
	int i;
	public void run()
	{
			System.out.println("class demo2");
		
		for(i=1;i<5;i++)
		{
			System.out.println(i);
		}
	}
		
		public static void main(String arg[])
		{
			demo12 d1=new demo12();
			demo1234 d3=new demo1234();
			demo126 d6=new demo126();
			demo12345 d5=new demo12345();
			demo123 d2=new demo123();
			
			d1.start();
			d2.start();
			d3.start();
			d6.start();
			d5.start();
		}
}