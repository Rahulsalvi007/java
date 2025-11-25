import java.util.*;

class items
{
	public static void main(String arg[])
	{
		Scanner sc= new Scanner(System.in);

		int price,q,amount;
		String Iname;
		
		System.out.print("Enter Item Name-");
		Iname=sc.next();
		
		System.out.print("Enetr Item Quantity-");
		q=sc.nextInt();
		
		System.out.print("Enter Item price-");
		price=sc.nextInt();
		
		amount=q*price;
		
		System.out.println("Item Name = "+Iname);
		System.out.println("Item Price = "+price);
		System.out.println("Item Quantity = "+q);
		System.out.println("Total Amount = "+amount);
		
	}
}