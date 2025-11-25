import java.util.*;
class demo1
{
	void view()
	{
		System.out.print("Class Demo1");
	}
}
class demo2
{
	void display()
	{
		System.out.print("class Demo2");
	}
}
class demo3
{
	void show()
	{
		System.out.print("Class Demo3");
	}
}
class mainclass
{
	public static void main(String arg[])
	{
		demo1 d1=new demo1();
		demo2 d2=new demo2();
		demo3 d3=new demo3();
		
		d1.view();
		d3.show();
		d2.display();
	}
}