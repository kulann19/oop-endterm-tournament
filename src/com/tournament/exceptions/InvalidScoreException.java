package com.tournament.exceptions;

/**
 * Thrown when a match score does not make sense for the given sport
 * (e.g. a negative score, or an invalid chess result).
 */
public class InvalidScoreException extends Exception {

    public InvalidScoreException(String message) {
        super(message);
    }
}
