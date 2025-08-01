package service;

import model.Booking;
import model.Taxi;

public class BookingService {
	
	private TaxiService ts;
	static public int bookingCounter=1000;

    public BookingService(TaxiService ts) {
        this.ts = ts;
    }
	
	
	
	public Taxi addBooking(int customerId, char pickUp, char drop, int pickUpTime) {
	    Taxi taxi = null;
	    int minDist = Integer.MAX_VALUE;
	    int minEarning = Integer.MAX_VALUE;

	    for (Taxi t : ts.getTaxis()) {
	        if (!t.getIsFree()) continue;

	        int currDist = Math.abs(t.getCurrPoint() - pickUp);
	        int currEarning = t.getTotEarning();

	        if (currDist == minDist) {
	            if (currEarning < minEarning) {
	                taxi = t;
	                minEarning = currEarning;
	            }
	        } else if (currDist < minDist) {
	            taxi = t;
	            minDist = currDist;
	            minEarning = currEarning;
	        }
	    }

	    if (taxi != null) {
	        int distance = Math.abs(drop - pickUp) * 15;
	        int amount = 100 + Math.max(0, (distance - 5)) * 10;
	        int dropTime = pickUpTime + (distance / 15);

	        Booking booking = new Booking(
	            ++bookingCounter,
	            customerId,
	            pickUp,
	            drop,
	            pickUpTime,
	            dropTime,
	            amount
	        );

	        taxi.setCurrPoint(drop);
	        taxi.setTotEarning(taxi.getTotEarning() + amount);
	        taxi.addBooking(booking);

	        return taxi;
	    }

	    return null;
	}


	
	public void getTaxiDetail() {
		System.out.println("BookingID   CustomerID   From   To   PickupTime   DropTime   Amount");
		for(Taxi t:ts.getTaxis()) {
			for(Booking book:t.getBookings()) {
				System.out.println(book.getId()+"\t\t"+book.getCustomerId()+"\t  "+book.getPickUpPoint()
				+"      "+book.getDropPoint()+"\t"+book.getPickUpTime()+"\t\t"+book.getDropTime()+"\t"+book.getAmount());
				
			}
		}
	}
}
