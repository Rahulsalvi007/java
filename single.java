import java.util.*;
class demo1
{
	void show()
	{
		System.out.println("class demo1");
		
	}
}
class demo2 extends demo1
{
	void display()
	{
		System.out.println("class demo2");		
	}
}
class single
{
	public static void main(String arg[])
	{
	demo2 d2=new demo2();
	d2.show();
	d2.display();
	}
}