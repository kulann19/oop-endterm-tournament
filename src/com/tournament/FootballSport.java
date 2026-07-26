package com.tournament;

import com.tournament.exceptions.InvalidScoreException;

/**
 * Football rules: score is number of goals (non-negative integers).
 * Win = 3 points, draw = 1 point, loss = 0 points.
 */
public class FootballSport extends Sport {

    public FootballSport() {
        super("Football");
    }

    @Override
    public void validateScore(double scoreA, double scoreB) throws InvalidScoreException {
        if (scoreA < 0 || scoreB < 0) {
            throw new InvalidScoreException("Football score cannot be negative.");
        }
        if (scoreA != Math.floor(scoreA) || scoreB != Math.floor(scoreB)) {
            throw new InvalidScoreException("Football score must be a whole number of goals.");
        }
    }

    @Override
    public int calculatePoints(double scoreA, double scoreB) {
        if (scoreA > scoreB) return 3;   // win
        if (scoreA == scoreB) return 1;  // draw
        return 0;                        // loss
    }
}
