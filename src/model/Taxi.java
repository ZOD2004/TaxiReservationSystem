package model;

import java.util.ArrayList;
import java.util.List;

public class Taxi {
	private int id;
	private int totEarning;
	private char currPoint;
	private boolean isFree;
	private List<Booking> bookings = new ArrayList<>();
	
	public Taxi(int id) {
		this.id=id;
		this.totEarning=0;
		this.currPoint='A';
		this.isFree=true;
	}
	

	public boolean getIsFree() {
		return isFree;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public List<Booking> getBookings() {
		return bookings;
	}

	public void setBookings(List<Booking> bookings) {
		this.bookings = bookings;
	}

	public int getTotEarning() {
		return totEarning;
	}

	public void setTotEarning(int totEarning) {
		this.totEarning = totEarning;
	}

	public char getCurrPoint() {
		return currPoint;
	}

	public void setCurrPoint(char currPoint) {
		this.currPoint = currPoint;
	}

	public void setFree(boolean isFree) {
		this.isFree = isFree;
	}


	public void addBooking(Booking booking) {
		bookings.add(booking);
		
	}
	
	
	
	
	
}
