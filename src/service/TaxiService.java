package service;

import java.util.ArrayList;
import java.util.List;

import model.Taxi;

public class TaxiService {
	
	List<Taxi>taxis=new ArrayList<>();
	
	public void addTaxi(int n) {
		for(int i=1;i<=n;i++) {
			Taxi taxi=new Taxi(i);
			taxis.add(taxi);
		}
	}
	
	public String getTaxiDetails(Taxi t) {
		return "Taxi-" + t.getId() + " Total Earnings: Rs." + t.getTotEarning();
	}
		
	public List<Taxi> getTaxis() {
		return taxis;
	}

	public Taxi getTaxiById(int id) {
		for(Taxi t:taxis) {
			if(t.getId() == id) {
				return t;
			}
		}
		return null;
	}
}
