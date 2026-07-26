package com.tournament;

/**
 * Interface implemented by classes that involve a monetary entry fee.
 */
public interface Payable {

    /**
     * @return the entry fee that must be paid to participate.
     */
    double calculateEntryFee();
}
