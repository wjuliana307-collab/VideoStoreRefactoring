package com.cleancode.martinfowler.videostore;

public class NewRelease extends Movie
{
	public NewRelease(String title) {
		super(title);
	}
	
	@Override
	public double determineAmount(int daysRented) {
		return daysRented * 3;
	}
	
	@Override
	public int determineFrequentRenterPoints(int daysRented) {
		int points = 1;
		if (daysRented > 1)
			points++;
		return points;
	}
}
