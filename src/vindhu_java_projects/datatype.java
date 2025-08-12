package vindhu_java_projects;

public class datatype {

	public static void main(String[] args) {
		int orderID = 101;
		double price = 299.99;
		boolean isdelivered = false;
		char rating = 'A';
		float deliveryDistance = 5.3f;
		long deliveryBoyPhone =636233586;
		byte deliverytime = 45;
		short restaurantid = 12;
		
		String customerName = "Anjali";
		String fooditem[] = {"burger","pizza"};
		
		System.out.println("Order Summary");
		System.out.println("Customer Name: "+customerName);
		System.out.println("Order Id: "+orderID);
		System.out.println("Restaurant id: "+restaurantid);
		System.out.println("Delivery boy number: "+deliveryBoyPhone);
		System.out.println("Food items: ");
		for(String item:fooditem)
		{
			System.out.println("- "+item);
		}
		System.out.println("Total price: "+price);
		System.out.println("Deliver distance: "+deliveryDistance);
		System.out.println("is delivered: "+isdelivered);
		System.out.println("Rating: "+rating);
	}

}
