package com.tournament;

/**
 * Interface implemented by any entity that can be ranked
 * inside a tournament (a single player or a whole team).
 */
public interface Rankable {

    /**
     * @return current ranking score of the entity.
     */
    int getRanking();

    /**
     * Increases the ranking score after a match result.
     * @param points points to add (can be negative for penalties)
     */
    void updateRanking(int points);
}
