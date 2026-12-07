
package counter;

/**
 * Defines a contract for analysing sentences.
 */
public interface Counter {

    /**
     * Counts the number of words in a sentence.
     *
     * @param sentence the input string to analyse
     * @return the total number of words
     */
    int countWords(String sentence);

    /**
     * Counts the alphabetic letters in a sentence.
     *
     * @param sentence the input string to analyse
     * @return the total number of letters
     */
    int countLetters(String sentence);

    /**
     * Calculates the total character length of a sentence,
     * including spaces.
     *
     * @param sentence the input string to analyse
     * @return the total number of characters
     */
    int getLength(String sentence);
}
