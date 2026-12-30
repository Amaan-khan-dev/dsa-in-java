
/*
 * Problem: Count Positive, Negative and Zero Elements
 *
 * Topic: Arrays
 * Subtopic: Basic Counting Problems
 * Difficulty: Easy
 *
 * Description:
 * Count the positive, negative and zero elements
 * present in a given integer array.
 *
 * Approach:
 * Traverse the array using a for loop.
 * Use if-else conditions to classify each element.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class CountPositiveNegativeAndZeros {

    public static void main(String[] args) {

        int[] arr = {10, -5, 0, 20, -3, 0, 7};

        int positive = 0;
        int negative = 0;
        int zero = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > 0) {
                positive++;
            }
            else if (arr[i] < 0) {
                negative++;
            }
            else {
                zero++;
            }
        }

        System.out.println("Positive numbers: " + positive);
        System.out.println("Negative numbers: " + negative);
        System.out.println("Zeros: " + zero);
    }
}
