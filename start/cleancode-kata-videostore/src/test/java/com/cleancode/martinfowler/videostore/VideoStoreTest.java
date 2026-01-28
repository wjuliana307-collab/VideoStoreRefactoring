package com.cleancode.martinfowler.videostore;


import org.junit.Before;
import org.junit.Test;

import com.cleancode.martinfowler.videostore.Statement;
import com.cleancode.martinfowler.videostore.Movie;
import com.cleancode.martinfowler.videostore.Rental;

import static org.junit.Assert.*;

public class VideoStoreTest {

    private static final double DELTA = 0.001;
    private Statement statement;
    private Movie newReleaseMovie1;
    private Movie newReleaseMovie2;
    private Movie childrensMovie;
    private Movie regularMovie1;
    private Movie regularMovie2;
    private Movie regularMovie3;

    @Before
    public void setUp() {
        statement = new Statement("Customer");
        newReleaseMovie1 = new NewRelease("New Release 1");
        newReleaseMovie2 = new NewRelease("New Release 2");
        childrensMovie = new Childrens("Childrens");
        regularMovie1 = new Regular("Regular 1");
        regularMovie2 = new Regular("Regular 2");
        regularMovie3 = new Regular("Regular 3");
    } 

    @Test
    public void testSingleNewReleaseStatementTotals() {
        statement.addRental(new Rental(newReleaseMovie1, 3));
        
        statement.generate();
        assertEquals(9.0, statement.getTotal(), DELTA);
        assertEquals(2, statement.getFrequentRenterPoints());
    }

    @Test
    public void testDualNewReleaseStatementTotals() {
        statement.addRental(new Rental(newReleaseMovie1, 3));
        statement.addRental(new Rental(newReleaseMovie2, 3));
        
        statement.generate();
        assertEquals(18.0, statement.getTotal(), DELTA);
        assertEquals(4, statement.getFrequentRenterPoints());
    }

    @Test
    public void testSingleChildrensStatementTotals() {
        statement.addRental(new Rental(childrensMovie, 3));
        
        statement.generate();
        assertEquals(1.5, statement.getTotal(), DELTA);
        assertEquals(1, statement.getFrequentRenterPoints());
    }

    @Test
    public void testMultipleRegularStatementTotals() {
        statement.addRental(new Rental(regularMovie1, 1));
        statement.addRental(new Rental(regularMovie2, 2));
        statement.addRental(new Rental(regularMovie3, 3));

        statement.generate();
        assertEquals(7.5, statement.getTotal(), DELTA);
        assertEquals(3, statement.getFrequentRenterPoints());
    }

    @Test
    public void testMultipleRegularStatementFormat() {
        statement.addRental(new Rental(regularMovie1, 1));
        statement.addRental(new Rental(regularMovie2, 2));
        statement.addRental(new Rental(regularMovie3, 3));

        String expected = "Rental Record for Customer\n" +
                          "\tRegular 1\t2.0\n" +
                          "\tRegular 2\t2.0\n" +
                          "\tRegular 3\t3.5\n" +
                          "You owed 7.5\n" +
                          "You earned 3 frequent renter points\n";

        assertEquals(expected, statement.generate());
    }
}