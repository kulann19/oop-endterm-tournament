package com.tournament;

import com.tournament.exceptions.InvalidScoreException;

/**
 * Abstract class representing a sport discipline.
 * Each concrete sport defines its own rules for:
 *  - validating a match score,
 *  - converting a score into ranking points (calculatePoints).
 * This is the main source of polymorphism in the project:
 * the program works with "Sport s" references, but the actual
 * behaviour depends on the real runtime type (Football/Chess/Tennis).
 */
public abstract class Sport {

    private String name;

    public Sport(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    /**
     * Validates a raw match score for this sport.
     * @throws InvalidScoreException if the score is not valid for the sport
     */
    public abstract void validateScore(double scoreA, double scoreB) throws InvalidScoreException;

    /**
     * Converts a match result into ranking points awarded to the winner.
     */
    public abstract int calculatePoints(double scoreA, double scoreB);

    @Override
    public String toString() {
        return name;
    }
}
