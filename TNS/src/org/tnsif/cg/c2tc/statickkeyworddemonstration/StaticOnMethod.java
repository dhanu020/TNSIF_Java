package org.tnsif.cg.c2tc.statickkeyworddemonstration;

class Billutil
{
	static double calculateGST(double amount, double gstpercent)
	{
		return amount*gstpercent/100;
	}
	static double getTotal(double amount, double gstPercent)
	{
		return amount+calculateGST(amount,gstPercent);
	}
}
public class StaticOnMethod {
	
	public static void main(String[] args) {
		// No object is created. Call with the Class name.
		System.out.println("Item 1 GST :"+Billutil.calculateGST(1000,18));
		System.out.println("Item 1 total :"+Billutil.getTotal(1000,18));
		
		
		System.out.println("Item 2 GST :"+Billutil.calculateGST(500,5));
		System.out.println("Item 2 total :"+Billutil.getTotal(500,5));
		

	}

}
