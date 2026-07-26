package com.tournament;

import com.tournament.exceptions.InvalidScoreException;

/**
 * Chess rules: result must be 1-0, 0-1 or 0.5-0.5.
 * Win = 2 points, draw = 1 point each, loss = 0 points.
 */
public class ChessSport extends Sport {

    public ChessSport() {
        super("Chess");
    }

    @Override
    public void validateScore(double scoreA, double scoreB) throws InvalidScoreException {
        boolean valid =
                (scoreA == 1 && scoreB == 0) ||
                (scoreA == 0 && scoreB == 1) ||
                (scoreA == 0.5 && scoreB == 0.5);
        if (!valid) {
            throw new InvalidScoreException("Chess result must be 1-0, 0-1 or 0.5-0.5.");
        }
    }

    @Override
    public int calculatePoints(double scoreA, double scoreB) {
        if (scoreA > scoreB) return 2;
        if (scoreA == scoreB) return 1;
        return 0;
    }
}
