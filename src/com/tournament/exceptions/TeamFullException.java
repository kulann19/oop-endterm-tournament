package com.tournament.exceptions;

/**
 * Thrown when trying to add a player to a team that has
 * already reached its maximum number of players.
 */
public class TeamFullException extends Exception {

    public TeamFullException(String message) {
        super(message);
    }
}
