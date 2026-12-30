/* Maximum Subarray Sum
(Hard · Interview Classic)

Given an integer array, find the maximum sum of a contiguous subarray.

Example:
Input: [-2, 1, -3, 4, -1, 2, 1, -5, 4]

Output: 6

Subarray: [4, -1, 2, 1]

Requirements:
- First solve using brute force.
- Then optimize.
- Handle all-negative arrays.
- Handle large integer values without overflow.
- Explain the time and space complexity of both approaches. */


public class MaximumSubarray {

    public static void main(String[] args) {

        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        long maxSum = Long.MIN_VALUE;

        int start = 0;
        int end = 0;

        for (int i = 0; i < arr.length; i++) {

            long sum = 0;

            for (int j = i; j < arr.length; j++) {

                sum += arr[j];

                if (sum > maxSum) {
                    maxSum = sum;
                    start = i;
                    end = j;
                }
            }
        }

        System.out.println("Maximum Sum: " + maxSum);

        System.out.print("Subarray: [");

        for (int i = start; i <= end; i++) {
            System.out.print(arr[i]);

            if (i < end) {
                System.out.print(", ");
            }
        }

        System.out.println("]");
    }
}