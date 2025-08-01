package Main;

import java.util.Scanner;

import model.Taxi;
import service.BookingService;
import service.TaxiService;

public class Main {
	static TaxiService ts;
	static BookingService bs;
	public static void main(String[] args) {
		
		int customerCounter = 0;
		final Scanner sc = new Scanner(System.in);
		ts = new TaxiService();
		
		ts.addTaxi(4);
		
		
		bs = new BookingService(ts);
		
		do {
			System.out.println("\n1)Display Taxi Detail\n2)Book a Taxi\n3)Get Total Earning Of Taxi\n4)Exit");
			int swi = sc.nextInt();
			sc.nextLine();
			switch(swi) {
				case 1:
					bs.getTaxiDetail();
					break;
				case 2:
				    System.out.println("Enter PickUp point (A, B, C, D, E, F):");
				    String pickUp = sc.next().toUpperCase();

				    System.out.println("Enter Drop point (A, B, C, D, E, F):");
				    String drop = sc.next().toUpperCase();

				    System.out.println("Enter PickUp Time:");
				    int pickUpTime = sc.nextInt();
				    sc.nextLine();

				    Taxi t = addBooking(bs, ++customerCounter, pickUp.charAt(0), drop.charAt(0), pickUpTime);

				    if (t == null) {
				        System.out.println("No Taxi Booked");
				    } else {
				        System.out.println("Taxi-" + t.getId() + " is allotted.");
				    }
				    break;
				case 3:
					System.out.println("Enter Taxi id: ");
					int id=sc.nextInt();
					sc.nextLine();
					System.out.println(getTotEarn(id));;
					break;
				case 4:
					break;	
				default:
					System.out.println("Invalid Entry!\nTry Again");
			}
			
		}while(true);
		
	}
	public static String getTotEarn(int id) {
		Taxi t = ts.getTaxiById(id);
		return ts.getTaxiDetails(t);
	}
	public static Taxi addBooking(BookingService bs, int customerId, char pickUp, char drop, int pickUpTime) {
	    return bs.addBooking(customerId, pickUp, drop, pickUpTime);
	}


}
