package buspackage;

import java.sql.SQLException;
import java.util.Date;
import java.util.Scanner;


public class Customer {

	void customer() throws ClassNotFoundException, SQLException {

		Booking book=new Booking();
		Bus bus=new Bus();


		Scanner scan=new Scanner(System.in);
		int option=0;
		while(option!=5) {


			System.out.println("Do you want to Booking press--->1");
			System.out.println("Enter your destination. We'll show matching buses. ------>2");
			System.out.println("Do you want to CANCELING the ticket press--->3");
			System.out.println("Do You Want To Change The Date Press--->4");
			System.out.println("Exit---5");

			System.out.println("");
			System.out.println("Enter the option Here..");	
			option=scan.nextInt();


			switch (option) {
			case 1: {
				System.out.println("This is our bus details");
				bus.businfo();
				System.out.println("");
				book.booking();
				if(book.Availableseats()) {
					bookingDAO bookingdao=new bookingDAO();

					if (book.date.before(book.today)) {
						System.out.println("❌ Booking failed: You can't enter a past date.");
						System.out.println("");

					}
					else {
						bookingdao.addbooking(book);
						System.out.println("\n=====================================================");
						System.out.println("               BUS TICKET CONFIRMATION       ");
						System.out.println("======================================================");
						System.out.printf("%-30s: %s\n", "Passenger Name", book.name);
						System.out.printf("%-30s: %s\n", "Email ID", book.mail_id);
						System.out.printf("%-30s: %s\n", "Phone Number", book.phone_no);
						System.out.printf("%-30s: %s\n", "Booked Date", book.date);
						System.out.printf("%-30s: %s\n", "Bus No", book.busno);
						System.out.printf("%-30s: %s\n", "From", book.From);
						System.out.printf("%-30s: %s\n", "To", book.To);
						System.out.printf("%-30s: %s / %s\n", "Pick Up Point / Time ",bus.bus1_PickupPoint ,bus.bus1_pick_Time);
						System.out.printf("%-30s: %s / %s\n", "Drop-off Point / Time ",bus.bus1_Drop_offPoint ,bus.bus1_drop_time);
						System.out.printf("%-30s: %s\n", "Payment Option" ,book.payment);
						System.out.printf("%-30s: %s\n", "Total Amount", book.amount);
						System.out.printf("%-30s: %s\n", "Unique OTP", book.OTP);

						System.out.println("-------------------------------------");
						System.out.println("Please keep this ticket safe.");
						System.out.println("Kindly Request Remember Your *Unique number*");
						System.out.println("Thank you for choosing our service!");
						System.out.println("=====================================\n");
					} }
				else {
					System.out.println("SORRY Seats Not Available in This Date..., Try Another Date..");
					System.out.println("");
				}

				break;
			}
			case 2:{
				bus.Usearch();
				break;
			}
			case 3:{
				System.out.println("Enter Your Unique Number"); 
				int Unique=scan.nextInt();
				book.AddCancelData(Unique);
				break;
			}
			case 4: {
				book.ChangeDate();
				break;
			}
			case 5:{
				System.out.println("Thanks For Visiting Our Site");
				break;
			}
			default:
				System.out.println("Sorry Sir You Enter The Wrong Option");
			}

		} 
	}
}
