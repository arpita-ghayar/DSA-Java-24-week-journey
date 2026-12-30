/* Longest Consecutive Character Sequence
(Medium–Hard)

Given a String, find the longest consecutive sequence of identical characters.

Example:
Input: "aaabbccccddeee"

Output:
Character: c
Length: 4

Requirements:
- Use character traversal.
- Return the character and sequence length.
- Handle empty strings.
- If multiple sequences have equal maximum length, return the earliest one.
Bonus: Implement the solution using a StringBuilder to construct a compressed representation.

Example:
Input: "aaabbcccc"
Output: "a3b2c4" */


public class ConsecutiveCharacter {

    public static void main(String[] args) {

        String str = "aaabbccccddee";

        if (str.isEmpty()) {
            System.out.println("Empty String");
            return;
        }

        char currentChar = str.charAt(0);
        int currentCount = 1;

        char maxChar = currentChar;
        int maxCount = 1;

        for (int i = 1; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch == currentChar) {
                currentCount++;
            } else {
                currentChar = ch;
                currentCount = 1;
            }

            if (currentCount > maxCount) {
                maxCount = currentCount;
                maxChar = currentChar;
            }
        }

        System.out.println("Character: " + maxChar);
        System.out.println("Length: " + maxCount);
    }
}