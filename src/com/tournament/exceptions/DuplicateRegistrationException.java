package com.tournament.exceptions;

/**
 * Thrown when a player tries to register for a tournament
 * they are already registered in.
 */
public class DuplicateRegistrationException extends Exception {

    public DuplicateRegistrationException(String message) {
        super(message);
    }
}
