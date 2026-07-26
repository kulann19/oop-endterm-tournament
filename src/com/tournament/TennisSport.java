package com.tournament;

import com.tournament.exceptions.InvalidScoreException;

/**
 * Tennis rules: score represents sets won (0-3), no draws allowed.
 * Win = 2 points, loss = 0 points.
 */
public class TennisSport extends Sport {

    public TennisSport() {
        super("Tennis");
    }

    @Override
    public void validateScore(double scoreA, double scoreB) throws InvalidScoreException {
        if (scoreA < 0 || scoreB < 0 || scoreA > 3 || scoreB > 3) {
            throw new InvalidScoreException("Tennis sets must be between 0 and 3.");
        }
        if (scoreA == scoreB) {
            throw new InvalidScoreException("Tennis match cannot end in a draw.");
        }
    }

    @Override
    public int calculatePoints(double scoreA, double scoreB) {
        return scoreA > scoreB ? 2 : 0;
    }
}
