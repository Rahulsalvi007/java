
class thread1 extends Thread
{
	int i;
	
	public void run()
	{
		System.out.println("Display");
		for(i=0;i<5;i++)
		{
			System.out.println(i);
		}
	}	
	public static void main(String arg[])
	{
		thread1 t1=new thread1();
		thread1 t2=new thread1();
		thread1 t3=new thread1();
		thread1 t4=new thread1();
		
		t1.start();
		t2.start();
		t3.start();
		t4.start();
		
	}
}