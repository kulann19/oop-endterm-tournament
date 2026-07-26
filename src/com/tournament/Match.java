package com.tournament;

import java.time.LocalDate;
import com.tournament.exceptions.InvalidScoreException;

/**
 * Represents a single match between two players inside a tournament.
 * playerA / playerB are declared as the abstract type "Player" but hold
 * references to concrete objects (IndividualPlayer or TeamPlayer) -
 * this is the "parent class reference to a child class object" requirement.
 */
public class Match {

    private int id;
    private Player playerA;
    private Player playerB;
    private double scoreA;
    private double scoreB;
    private LocalDate date;
    private Sport sport;

    // Overload #1: create a match without a result yet
    public Match(int id, Player playerA, Player playerB, Sport sport, LocalDate date) {
        this.id = id;
        this.playerA = playerA;
        this.playerB = playerB;
        this.sport = sport;
        this.date = date;
        this.scoreA = 0;
        this.scoreB = 0;
    }

    // Overload #2: create a match with a result already known
    public Match(int id, Player playerA, Player playerB, Sport sport, LocalDate date,
                 double scoreA, double scoreB) throws InvalidScoreException {
        this(id, playerA, playerB, sport, date);
        setResult(scoreA, scoreB);
    }

    /**
     * Sets the match result. Validation and point calculation are
     * delegated polymorphically to the concrete Sport object.
     */
    public void setResult(double scoreA, double scoreB) throws InvalidScoreException {
        sport.validateScore(scoreA, scoreB);        // polymorphic call
        this.scoreA = scoreA;
        this.scoreB = scoreB;

        int pointsA = sport.calculatePoints(scoreA, scoreB);
        int pointsB = sport.calculatePoints(scoreB, scoreA);
        playerA.updateRanking(pointsA);
        playerB.updateRanking(pointsB);
    }

    public int getId() {
        return id;
    }

    public Player getPlayerA() {
        return playerA;
    }

    public Player getPlayerB() {
        return playerB;
    }

    public double getScoreA() {
        return scoreA;
    }

    public double getScoreB() {
        return scoreB;
    }

    public LocalDate getDate() {
        return date;
    }

    public Sport getSport() {
        return sport;
    }

    @Override
    public String toString() {
        return "[" + sport + "] " + playerA.getFullName() + " " + scoreA +
                " - " + scoreB + " " + playerB.getFullName() + " (" + date + ")";
    }
}
