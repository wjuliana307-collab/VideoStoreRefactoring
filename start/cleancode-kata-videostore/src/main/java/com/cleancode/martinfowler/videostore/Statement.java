package com.cleancode.martinfowler.videostore;

import java.util.ArrayList;
import java.util.List;

public class Statement 
{
	private String customerName;
	private List<Rental> rentals = new ArrayList<> ();
	private double totalAmount = 0;
	private int frequentRenterPoints = 0;
	
	public Statement (String customerName) {
		this.customerName = customerName;
	}
	
	public void addRental (Rental rental) {
		rentals.add (rental);
	}
	
	public double getTotal() {
		return totalAmount;
	}
	
	public int getFrequentRenterPoints() {
		return frequentRenterPoints;
	}
	
	public String generate () {
		clearTotals();
		String statementText = createHeader();
		statementText += createRentalLines();
		statementText += createFooter();
		
		return statementText;
	}
	
	private void clearTotals() {
		totalAmount = 0;
		frequentRenterPoints = 0;
	}
	
	private String createHeader() {
		return String.format("Rental Record for %s\n", customerName);
	}
	
	private String createRentalLines() {
		String rentalLinesText = "";
		
		for (Rental rental :rentals) {
			rentalLinesText += createRentalLine(rental);
		}
		
		return rentalLinesText;
	}
	
	private String createRentalLine(Rental rental) {
		double rentalAmount = rental.determineAmount();
		int points = rental.determineFrequentRenterPoints();
		
		frequentRenterPoints += points;
		totalAmount += rentalAmount;
		
		return formatRentalLine(rental, rentalAmount);
	}
	
	private String formatRentalLine(Rental rental, double rentalAmount) {
		return String.format("\t%s\t%s\n", 
		                     rental.getTitle(), 
		                     String.valueOf(rentalAmount));
	}
	
	private String createFooter() {
		return "You owed " + String.valueOf(totalAmount) + "\n" +
		       "You earned " + String.valueOf(frequentRenterPoints) + " frequent renter points\n";
	}
}
