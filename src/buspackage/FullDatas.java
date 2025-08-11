package buspackage;

import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class FullDatas {


	Date date;
	Scanner scan=new Scanner(System.in);

	AllDataDAO alldatadao=new AllDataDAO();
	public void insertnewtable() throws ClassNotFoundException, SQLException {

		System.out.println("Enter the BUSNO: ");
		int busnum=scan.nextInt();
		scan.nextLine();
		System.out.println("Enter the Date------>this formate ->dd-mm-yyyy");

		String sdate=scan.nextLine();
		SimpleDateFormat simpledate=new SimpleDateFormat("dd-MM-yyyy");
		try {
			date=simpledate.parse(sdate);
		} catch (ParseException e) {
			System.out.println("Invalid Date Formet");
		}
		alldatadao.AddDatas(busnum, date);

	}

	public void previousdata() {
		//		AllDataDAO alldatadao=new AllDataDAO();
		System.out.println("Enter The Bus Number");
		int busno=scan.nextInt();
		try {
			alldatadao.AllBooking(busno);

		}
		catch(Exception e) {
			System.out.println(e);
		}

	}


	public void Canceldetails() {
		try {
			alldatadao.Canceldata();
		}
		catch(Exception e) {
			System.out.println("somethink wrong");
		}
	}












}
