package vindhu_java_projects;

public class type_casting {

	public static void main(String[] args) {
		int quality = 3;
		double priceperitem = 99.50;
		double totalprice = quality*priceperitem;
							
		double discount = 10.75;
		int roundedDiscount = (int)discount;
							
		double finalAmount = totalprice-roundedDiscount;
							
		System.out.println("Online shopping summary");
		System.out.println("Final amount: "+finalAmount);
	}

}
