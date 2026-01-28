package com.cleancode.martinfowler.videostore;

public class Childrens extends Movie
{
	public Childrens(String title) {
		super(title);
	}
	
	@Override
	public double determineAmount(int daysRented) {
		double rentalAmount = 1.5;
		if (daysRented > 3)
			rentalAmount += (daysRented - 3) * 1.5;
		return rentalAmount;
	}
	
	@Override
	public int determineFrequentRenterPoints(int daysRented) {
		return 1;
	}
}
