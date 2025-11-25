import java.util.*;
interface demo1
{
	void view();
}

interface demo2
{
	void show();
}

interface demo3
{
	void display();
}
interface demo4
{
	void output();
}

class interface1 implements demo1, demo2, demo3,demo4
{
	
		public void view()
		{
			System.out.println("I am View");
		}
		
		public void show()
		{
			System.out.println("I am show");
		}
		
		public void display()
		{
			System.out.println("I am display");
		}
		
		public void output()
		{
			System.out.println("I am output");
		}
		public static void main(String arg[])
		{		
			interface1 obj=new interface1();
			obj.view();
			obj.show();
			obj.display();
			obj.output();
		}
}

