package buspackage;


import java.sql.SQLException;
import java.util.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.text.ParseException;

public class Booking {

	String name;
	int age;
	String mail_id;
	long phone_no;
	Date date;
	int busno;
	String From;
	String To;
	int OTP;
	Date today;
	String payment;
	int amount;
	String cancel_reason;

	Scanner scan=new Scanner(System.in);
	public void booking() {	            //collecting the person data for booking

		Random rand=new Random();
		Bus bus=new Bus();

		System.out.println("ENTER YOUR NAME SIR/MADAM:");
		name=scan.nextLine();
		System.out.println("ENTER YOUR AGE SIR/MADAM:");
		age=scan.nextInt();
		scan.nextLine();
		System.out.println("ENTER YOUR NUMBER: ");
		String ph_no=""; //valid mobile number
		boolean value=true;
		while(value) {
			//this is phone_no valitation
			ph_no=scan.nextLine();	
			if(ph_no.length()==10) {
				phone_no=Long.parseLong(ph_no);
				value=false;
			}
			else {
				System.out.println("Invalid Phone Number. Please Enter the Correct Phone Number.In Ten Digits");
			}
		}
		System.out.println("ENTER YOUR MAIL-ID :");
		mail_id=scan.nextLine();
		System.out.println("Enter The BusNo: ");
		busno=scan.nextInt();
		scan.nextLine();
		System.out.println("Enter your Booking Date -----> this formate  dd-mm-yyyy");
		String bookdate=scan.nextLine();

		SimpleDateFormat simpledate=new SimpleDateFormat("dd-MM-yyyy");
		try {
			date=simpledate.parse(bookdate);
			today = new Date(); 

			String todayStr = simpledate.format(today);
			today = simpledate.parse(todayStr);	

		} catch (ParseException e) {
			System.out.println("Invalid Date Formet");
		}
		System.out.println("Enter From :");

		From=scan.nextLine();
		System.out.println("Enter To :");

		To=scan.nextLine();
		boolean paymentmethod=true;
		while(paymentmethod) {
			System.out.println("PhonePay ");
			System.out.println("G-Pay ");
			System.out.println("Card");
			String billpayment=scan.nextLine();
			if(billpayment.equals("phonepay") || billpayment.equals("gpay") || billpayment.equals("card")) {

				payment=billpayment;
				paymentmethod=false;
			}
			else {
				System.out.println("Enter the correct payment option");
			}
		}

		if(busno==1) {
			amount=bus.i;

		}
		else if(busno==2) {
			amount=bus.ii;
		}


		OTP=rand.nextInt(10000);


	}


	public boolean Availableseats() throws ClassNotFoundException, SQLException {       // available seat checking method
		busDAO busdao=new busDAO();
		bookingDAO bookingdao=new bookingDAO();

		int availableseat=busdao.busCapacity(busno);

		int booked=bookingdao.getBookedCount(busno,date);

		return booked<availableseat;

	}


	public void Cancelling(int Unique) {                //ticket canceling method

		bookingDAO bookingdao=new bookingDAO();

		try {
			bookingdao.Cancelticket(Unique);
		} catch (Exception e) {
			System.out.println("Your Unique number is Wrong");
		} 
	}


	public void AddCancelData(int OTP) {
		bookingDAO bookingdao=new bookingDAO();
																//reason why the person cancel the ticket
		System.out.println("1. Change in Travel Plans");
		System.out.println("2. Personal Emergency");
		System.out.println("3. Health Issues");
		System.out.println("4. Found an Earlier or Better Bus");
		System.out.println("5. Official Work Commitment");
		System.out.println("6. Train or Flight Rescheduled");
		System.out.println("7. Unable to Reach Pickup Point on Time");
		System.out.println("8. Family Function or Event Change");
		System.out.println("9. Got a Refundable Offer Elsewhere");
		System.out.println("10. Change in Destination");
		System.out.println("11. Booking Done by Mistake");
		System.out.println("");
		System.out.println("Enter the Option 1 to 11");
		String reason=scan.nextLine();

		switch(reason){
		case "1":{
			cancel_reason="Change in Travel Plans";
			break;
		}
		case "2":{
			cancel_reason=" Personal Emergency";
			break;
		}
		case "3":{
			cancel_reason="Health Issues";
			break;
		}
		case "4":{
			cancel_reason="Found an Earlier or Better Bus";
			break;
		}
		case "5":{
			cancel_reason=" Official Work Commitment";
			break;
		}
		case "6":{
			cancel_reason=" Train or Flight Rescheduled";
			break;
		}
		case "7":{
			cancel_reason=" Unable to Reach Pickup Point on Time";
			break;
		}
		case "8":{
			cancel_reason="Family Function or Event Change";
			break;
		}
		case "9":{
			cancel_reason="Got a Refundable Offer Elsewhere";
			break;
		}
		case "10":{
			cancel_reason=" Change in Destination";
			break;
		}
		case "11":{
			cancel_reason="Booking Done by Mistake";
			break;
		}
		default:{
			System.out.println("This  is Requiered So please select the option: ");
			return;
		}


		}

		try {
			bookingdao.Cancelpersons(OTP,cancel_reason);

		}catch (Exception e) {
			System.out.println(e+"   this part");
		}

	}

	public void BookingInFo() {                       //current  time  booking Information 
		bookingDAO bookingdao=new bookingDAO();
		System.out.println("Enter The Bus No: ");
		int busno=scan.nextInt();
		try {
			bookingdao.BUSPassengersInFo(busno);
		}
		catch (Exception e) {
			System.out.println(busno+" - Bus Not Available");	
		}
	}

	public void ChangeDate() {         // date change method
		bookingDAO bookingdao=new bookingDAO();
		System.out.println("Enter The Bus No:");
		busno=scan.nextInt();
		System.out.println("Enter Your  Uniqu Number:");
		int uniqu=scan.nextInt();
		scan.nextLine();

		System.out.println("Enter The Change Date:");
		String dates=scan.nextLine();


		SimpleDateFormat simpledate=new SimpleDateFormat("dd-MM-yyyy");
		try {
			date=simpledate.parse(dates);
		} catch (ParseException e) {
			System.out.println("Invalid Date Formet");
		}
		try {
			bookingdao.ChangeDate(busno, uniqu,date);
		} catch (Exception e) {
			System.out.println(e);
		}

	}


  









}