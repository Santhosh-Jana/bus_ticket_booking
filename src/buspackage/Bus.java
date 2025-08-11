package buspackage;

import java.sql.SQLException;
import java.util.Scanner;

public class Bus {

	String TravelsName="SJ Travels";
	String Busname;
	int busno;
	String busdriver;
	long phoneno;
	boolean ac;
	String from;
	String To;
	int busseats;
	int i=1000;
	int ii=900;
	String bus1_pick_Time ="09:30 PM" ;
	String bus1_drop_time="07:00 AM";
	String bus1_PickupPoint="Periyar , Mattuthavani , Anna Nagar , Arapalayam";
	String bus1_Drop_offPoint="Koyambedu Bus Stand , Tambaram , Chengalpattu , Perungalathur ";

	Scanner scan=new Scanner(System.in);

	//bus informations
	public void businfo(){

		busDAO busdao=new busDAO();
		try {
			busdao.displaybusInfo();
		} 
		catch (Exception e) {
			System.out.println(e);
		}
	}

	public void AddBus() {				//adding the new bus

		System.out.println("Enter The Bus Name:");
		Busname=scan.nextLine();
		System.out.println("Enter The New Bus Number:");
		busno=scan.nextInt();
		scan.nextLine();
		System.out.println("Enter The New Bus Driver Name:");
		busdriver=scan.nextLine();
		System.out.println("Driver mobile number :");
		phoneno=scan.nextLong();
		scan.nextLine();
		System.out.println("Enter the AC Availabity  --- like -- 0(is non-ac)---1(this ac)");
		int acvalue=scan.nextInt();
		scan.nextLine();
		ac = (acvalue != 0);
		System.out.println("Enter Where The Bus Going Place: From and To");
		System.out.println("From address: ");
		from=scan.nextLine();
		System.out.println("To adderss: ");
		To=scan.nextLine();
		System.out.println("Enter How Many Seats This Bus Has.");
		busseats=scan.nextInt();
		scan.nextLine();

	}
	public void Usearch() {
		busDAO busdao=new busDAO();
		System.out.println("Enter your going place: ");
		String place=scan.nextLine();

		try {
			busdao.Usersearch(place);
		} catch (Exception e) {

			System.out.println("this new onee "+e);
		} 
	}



}



