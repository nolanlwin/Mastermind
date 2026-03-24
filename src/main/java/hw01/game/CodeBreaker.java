/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2023
 * Instructor: Prof. Joshua Stough
 *
 * Section: MWF (10:00 AM - 10:50 AM)
 * Lab Section: Thursday (10:00 AM - 11:50 AM)
 *
 * Name: Nolan Lwin and Chang Min
 * Date: 10/12/23
 * Time: 12:23 PM
 *
 * Project: csci205_hw
 * Package: hw01
 * Class: CodeBreaker
 *
 * Lab Assignment: Lab
 *
 * Description: The abstract class that represents the code breaker.
 *
 * ****************************************
 */

package hw01.game;

/**
 * The abstract base class that represents a code breaker in the Mastermind game.
 * All code breaker implementations (user or solver) extend this class.
 */
public abstract class CodeBreaker {

    /** The current guess code. */
    protected String guessPegs;

    /**
     * Constructs a new CodeBreaker with an empty guess.
     */
    public CodeBreaker() {
        guessPegs = "";
    }

    /**
     * Gets the current guess pegs.
     * @return the current guess as a string
     */
    public String getGuessPegs() {
        return guessPegs;
    }

    /**
     * Sets the current guess pegs.
     * @param guessPegs the new guess
     */
    public void setGuessPegs(String guessPegs) {
        this.guessPegs = guessPegs;
    }
}