/* Deep Copy Challenge
(Hard)

Given a 2D integer array, create a completely independent copy.

Example:
int[][] original = {
    {1, 2},
    {3, 4}
};

Requirements:
- Create a deep copy.
- Modify the copied matrix.
- Prove that the original remains unchanged.
- Handle jagged arrays.
- Handle null rows. */


import java.util.Arrays;

public class ArrayDeepCopy {

    public static int[][] deepCopy(int[][] original) {

        if (original == null) {
            return null;
        }

        int[][] copy = new int[original.length][];

        for (int i = 0; i < original.length; i++) {

            // Handle null rows
            if (original[i] == null) {
                copy[i] = null;
                continue;
            }

            // Create a new row
            copy[i] = new int[original[i].length];

            // Copy elements
            for (int j = 0; j < original[i].length; j++) {
                copy[i][j] = original[i][j];
            }
        }

        return copy;
    }

    public static void main(String[] args) {

        int[][] original = {
            {1, 2},
            {3, 4}
        };

        int[][] copy = deepCopy(original);

        // Modify the copied matrix
        copy[0][0] = 99;
        copy[1][1] = 88;

        System.out.println("Original:");
        System.out.println(Arrays.deepToString(original));

        System.out.println("Copy:");
        System.out.println(Arrays.deepToString(copy));
    }
}