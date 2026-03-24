/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2023
 * Instructor: Prof. Joshua Stough
 *
 * Name: Nolan Lwin and Chang Min
 * Section: 02
 * Date: 10/11/2023
 * Time: 10:29 AM
 *
 * Project: csci205_hw
 * Package: hw01
 * Class: CodeMaker
 *
 * Description: The class checks the current guess and generates a scoring peg message
 *
 * ****************************************
 */

package hw01.game;

import java.util.HashMap;
import java.util.Random;

/**
 * The class checks the current guess and generates a scoring peg message
 */
public class CodeMaker {

    /**
     * The secret code that the codebreaker is trying to guess
     */
    private String secretCode;

    /**
     * The current guess that the codebreaker has made
     */
    private String currentGuess;

    /** The random object used to generate the secret code. */
    private final Random rand = new Random();

    /** Default code length for the game. */
    public static final int CODE_LENGTH = 4;

    /** Minimum peg value (inclusive). */
    public static final int MIN_PEG_VALUE = 1;

    /** Maximum peg value (inclusive). */
    public static final int MAX_PEG_VALUE = 6;

    /**
     * Default constructor for codemaker
     */
    public CodeMaker() {
        this.secretCode = "";
        this.currentGuess = "";
    }

    /**
     * Generates and sets a random secret code with CODE_LENGTH digits.
     * Each digit is between MIN_PEG_VALUE and MAX_PEG_VALUE (inclusive).
     */
    public void generateCode() {
        StringBuilder code = new StringBuilder(CODE_LENGTH);
        for (int i = 0; i < CODE_LENGTH; i++) {
            code.append(rand.nextInt(MAX_PEG_VALUE - MIN_PEG_VALUE + 1) + MIN_PEG_VALUE);
        }
        setSecretCode(code.toString());
    }

    /**
     * Checks if the current guess matches the secret code.
     * @return true if the guess is correct, false otherwise
     */
    public boolean checkGuess() {
        return currentGuess.equalsIgnoreCase(secretCode);
    }

    /**
     * Evaluates the scoring pegs by comparing the current guess to the secret code.
     * @return a string representing the scoring pegs:
     *         '*' for correct position and color,
     *         '+' for correct color but wrong position,
     *         '-' for incorrect color
     */
    public String evaluateScoringPegs() {
        String[] guessStrArr = currentGuess.split("(?!^)");
        String[] codeStrArr = secretCode.split("(?!^)");
        StringBuilder scorePegMessage = new StringBuilder();

        int corrPosCorrNum = getCorrPosCorrNum(guessStrArr, codeStrArr);
        int corrNumNotPos = getCorrNumNotPos(guessStrArr, codeStrArr, corrPosCorrNum);

        // Constructing the Scoring Peg Message
        for (int i = 0; i < corrPosCorrNum; i++) {
            scorePegMessage.append("*");
        }
        for (int i = 0; i < corrNumNotPos; i++) {
            scorePegMessage.append("+");
        }
        for (int i = 0; i < CODE_LENGTH - (corrPosCorrNum + corrNumNotPos); i++) {
            scorePegMessage.append("-");
        }
        return scorePegMessage.toString();
    }

    /**
     * Returns the number of pegs that are in the correct position and color.
     * @param guessStrArr array containing the guess string's characters
     * @param codeStrArr array containing the code string's characters
     * @return the number of pegs that are in the correct position and color
     */
    public static int getCorrPosCorrNum(String[] guessStrArr, String[] codeStrArr) {
        int corrPosCorrNum = 0;
        for (int i = 0; i < guessStrArr.length; i++) {
            if (guessStrArr[i].equals(codeStrArr[i])) {
                corrPosCorrNum++;
            }
        }
        return corrPosCorrNum;
    }

    /**
     * Returns the number of pegs that are the correct color but not in the correct position.
     * @param guessStrArr array containing the guess string's characters
     * @param codeStrArr array containing the code string's characters
     * @param corrPosCorrNum the number of pegs in the correct position and color
     * @return the number of pegs that are the correct color but wrong position
     */
    public static int getCorrNumNotPos(String[] guessStrArr, String[] codeStrArr, int corrPosCorrNum) {
        // Count frequency of each character in guess
        HashMap<String, Integer> guessHashMap = new HashMap<>();
        for (String ch : guessStrArr) {
            guessHashMap.put(ch, guessHashMap.getOrDefault(ch, 0) + 1);
        }

        // Count frequency of each character in code
        HashMap<String, Integer> codeHashMap = new HashMap<>();
        for (String ch : codeStrArr) {
            codeHashMap.put(ch, codeHashMap.getOrDefault(ch, 0) + 1);
        }

        // Find total matching pegs (correct color regardless of position)
        int totalMatches = 0;
        for (String ch : codeHashMap.keySet()) {
            if (guessHashMap.containsKey(ch)) {
                totalMatches += Math.min(codeHashMap.get(ch), guessHashMap.get(ch));
            }
        }

        // Subtract pegs already counted as correct position and color
        return totalMatches - corrPosCorrNum;
    }

    /**
     * Gets the secret code.
     * @return the secret code
     */
    public String getSecretCode() {
        return secretCode;
    }

    /**
     * Sets the secret code.
     * @param secretCode the new secret code
     */
    public void setSecretCode(String secretCode) {
        this.secretCode = secretCode;
    }

    /**
     * Gets the current guess.
     * @return the current guess
     */
    public String getCurrentGuess() {
        return currentGuess;
    }

    /**
     * Sets the current guess.
     * @param currentGuess the new current guess
     */
    public void setCurrentGuess(String currentGuess) {
        this.currentGuess = currentGuess;
    }
}