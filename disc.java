import java.util.*;

class disc
{
	public static void main(String arg[])
	{
		Scanner sc=new Scanner(System.in);
		int p,a,q,dis,total;
		String item;
		
		System.out.print("Enetr Item Name:");
		item=sc.next();
		
		System.out.print("Enetr Item Quantity:");
		q=sc.nextInt();
		
		System.out.print("Enetr Items Price:");
		p=sc.nextInt();
		
		System.out.print("Enetr Discount");
		dis=sc.nextInt();
		
		a=p*q;
		total=a-dis;
		System.out.println("Item Name"+item);
		System.out.println("Item Quantity"+q);
		System.out.println("Item Price"+p);		
		System.out.println("Total Amount="+total);
		
		
	}
}