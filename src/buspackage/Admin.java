package buspackage;

import java.sql.SQLException;
import java.util.Scanner;

public class Admin {
	private String admin_name="santhosh";
	private String admin_password="jana@2003";

	public void login() {
		busDAO busdao=new busDAO();
		Booking book=new Booking();
		Bus bus=new Bus();
		FullDatas fulldata=new FullDatas();


		Scanner scan=new Scanner(System.in);
		System.out.println("Enter Your Username: ");
		String name=scan.nextLine();
		System.out.println("Enter Your PassWord: ");
		String password=scan.nextLine();

		if(admin_name.equals(name) && admin_password.equals(password)) {
			System.out.println("CORRECT PASSWORD");

			int option;
			while(true) {


				System.out.println("");
				System.out.println("Do You See Booking Information--- press---->1");
				System.out.println("Add A New Bus--- press ---------->2 ");
				System.out.println("The Travel is Over , So Should I delete Yesterday Data?---press--->3");
				System.out.println("Show The Previous Full Datas--Press---4 ");
				System.out.println("See all Delete Datas ----press------>5");

				System.out.println("");
				System.out.println("Entre Your Option: ");
				option=scan.nextInt();


				switch (option){
				case 1: {
					book.BookingInFo();
					break;
				}
				case 2:{
					bus.AddBus();
					try {
						busdao.AddBuses(bus);
					} catch (Exception e) {
						System.out.println(e);
					} 
					break;
				}
				case 3:{
					try {
						fulldata.insertnewtable();
					} catch (Exception e) {
						System.out.println(e);
					}
					break;

				}
				case 4:{
					fulldata.previousdata();
					break;
				}
				case 5:{
					fulldata.Canceldetails();
					break;
				}
				default:{
					System.out.println("You Enter a invalid Option");
				}
				}

			}

		}
		else {
			System.out.println("USER NAME PASSWORD NOT FOUNT");
		}
	}}
