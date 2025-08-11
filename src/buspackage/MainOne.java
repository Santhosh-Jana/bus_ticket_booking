package buspackage;

import java.sql.SQLException;
import java.util.*;
public class MainOne {

	public static void main(String[] args) {

		Scanner scan=new Scanner(System.in);

		Customer ctm=new Customer();
		Admin atmin=new Admin();

		System.out.println("WELCOME TO SJ TRAVELS");
		System.out.println("");

		System.out.println("ARE YOU ADMIN OR CUSTOMER");
		System.out.println("ARE YOU CUSTOMER PRESS-->1");
		System.out.println("ARE YOU ADMIN PRESS----->2");

		int option=scan.nextInt();

		switch (option) {
		case 1: {
			try {
				ctm.customer();
			}
			catch (Exception e) {
				System.out.println(e);
			}
			break;
		}
		case 2:{
			atmin.login();
			break;
		}
		default:
			System.out.println("YOU ENTER ABOVE THE OPTION");
		}

	}

}
