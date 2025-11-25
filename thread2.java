class thr1 extends Thread
{
	public void run()
	{
		int i;
			System.out.println("Class1");
		
		for(i=0;i<5;i++)
		{
			System.out.println(i);
		}
	}
}
class thr2 extends Thread
{
	public void run()
	{
			System.out.println("Class2");
		
		int i;
		for(i=0;i<6;i++)
		{
			System.out.println(i);
		}
	}
}
class thr3 extends Thread
{
	public void run()
	{
			System.out.println("Class3");
		
		int i;
		for(i=0;i<3;i++)
		{
			System.out.println(i);
		}
	}
}
class thr4 extends Thread
{
	public void run()
	{
			System.out.println("Class4");
		
		int i;
		for(i=0;i<7;i++)
		{
			System.out.println(i);
		}
	}
}

class thread2
{
	public static void main(String arg[])
	{
		thr1 t1=new thr1();
		thr2 t2=new thr2();
		thr3 t3=new thr3();
		thr4 t4=new thr4();
		
		t1.start();
		t2.start();
		t3.start();
		t4.start();
	}
}

