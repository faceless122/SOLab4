package camel;
/**
 * Authors: Lab 3
 * Date: 2024
 * Purpose: Utility class for generating random integers within a given range.
 * Public methods:
 *   - between(int min, int max): returns a random int in [min, max]
 */

import java.util.Random;

public class RandomNumber {

    private static final Random RANDOM = new Random();

    private RandomNumber() {
    }

    public static int between(int min, int max) {
        return min + RANDOM.nextInt(max - min + 1);
    }
}