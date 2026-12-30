/* String Transformation Without Extra String Objects
(Hard)

Given a String, reverse the order of words without reversing the characters within each word.

Example:
Input: "Java is powerful for DSA"

Output: "DSA for powerful is Java"

Requirements:
- Use StringBuilder.
- Handle multiple spaces.
- Handle leading and trailing spaces.
- Handle an empty String.
- Explain the time and space complexity.
Bonus: Preserve exactly the original spacing between words. */

public class ReverseWord {

    public static String reverseWords(String str) {

        if (str == null || str.isEmpty()) {
            return "";
        }

        StringBuilder sb = new StringBuilder();

        int i = str.length() - 1;

        while (i >= 0) {

            // Skip spaces
            while (i >= 0 && str.charAt(i) == ' ') {
                i--;
            }

            if (i < 0) {
                break;
            }

            // Mark the end of the word
            int end = i;

            // Find the beginning of the word
            while (i >= 0 && str.charAt(i) != ' ') {
                i--;
            }

            // Append the word directly
            sb.append(str, i + 1, end + 1);

            // Add space if more words remain
            if (i >= 0) {
                sb.append(' ');
            }
        }

        return sb.toString();
    }

    public static void main(String[] args) {

        String str = "Java is powerful for DSA";

        System.out.println(reverseWords(str));
    }
}

