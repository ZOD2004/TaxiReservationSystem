package model;

public class Booking {
	
	private int id;
	private int customerId;
	private char pickUpPoint;
	private char dropPoint;
	private int pickUpTime;
	private int dropTime;
	private int amount;
	
	
	public Booking(int id, int customerId, char pickUpPoint, char dropPoint, int pickUpTime, int dropTime, int amount) {
		super();
		this.id = id;
		this.customerId = customerId;
		this.pickUpPoint = pickUpPoint;
		this.dropPoint = dropPoint;
		this.pickUpTime = pickUpTime;
		this.dropTime = dropTime;
		this.amount = amount;
	}
	public char getPickUpPoint() {
		return pickUpPoint;
	}
	public void setPickUpPoint(char pickUpPoint) {
		this.pickUpPoint = pickUpPoint;
	}
	public char getDropPoint() {
		return dropPoint;
	}
	public void setDropPoint(char dropPoint) {
		this.dropPoint = dropPoint;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getCustomerId() {
		return customerId;
	}
	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}
	public int getDropTime() {
		return dropTime;
	}
	public void setDropTime(int dropTime) {
		this.dropTime = dropTime;
	}
	public int getAmount() {
		return amount;
	}
	public void setAmount(int amount) {
		this.amount = amount;
	}
	public int getPickUpTime() {
		return pickUpTime;
	}
	public void setPickUpTime(int pickUpTime) {
		this.pickUpTime = pickUpTime;
	}
	
	

}
