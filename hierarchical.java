import java.util.*;

class demo1
{
	void view()
	{
		System.out.println("class demo1");		
	}
}
 class demo2 extends demo1
 {
	 void show()
	 {
		System.out.println("class demo2");		 
	 }
 }
 class demo3 extends demo1
 {
	 void display()
	 {
		System.out.println("class demo3");		 
	 }
 }
 class hierarchical
 {
	 public static void main(String arg[])
	 {
		demo3 d3=new demo3();
		demo2 d2=new demo2();
		d3.view();
		d2.show();
		d3.display();
	 }
 }