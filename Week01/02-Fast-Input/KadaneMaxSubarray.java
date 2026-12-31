/* Problem  — Fast Input + Algorithm Optimization
   You are given N integers and need to find the maximum subarray sum.

   Compare:
    - Brute-force approach
    - Optimized Kadane’s algorithm
    - For each approach:
      Read input efficiently.

Analyze algorithm time complexity.
Analyze auxiliary space complexity.
Consider all-negative arrays.
Handle integer overflow.

Follow-up: If input is too large to store in an array, can you still solve this problem in one pass?*/



import java.io.BufferedInputStream;
import java.io.IOException;

public class KadaneMaxSubarray {

    static class FastScanner {
        BufferedInputStream in =
                new BufferedInputStream(System.in);

        long nextLong() throws IOException {
            int c;

            do {
                c = in.read();
            } while (c <= ' ' && c != -1);

            if (c == -1) {
                throw new IOException("Unexpected end of input");
            }

            boolean negative = false;

            if (c == '-') {
                negative = true;
                c = in.read();
            }

            long num = 0;

            while (c >= '0' && c <= '9') {
                num = num * 10 + (c - '0');
                c = in.read();
            }

            return negative ? -num : num;
        }
    }

    public static void main(String[] args) throws Exception {

        FastScanner fs = new FastScanner();

        int n = (int) fs.nextLong();

        if (n <= 0) {
            System.out.println("Empty array");
            return;
        }

        long currentSum = 0;
        long maxSum = Long.MIN_VALUE;

        for (int i = 0; i < n; i++) {

            long num = fs.nextLong();

            currentSum = Math.max(num, currentSum + num);

            maxSum = Math.max(maxSum, currentSum);
        }

        System.out.println("Maximum subarray sum: " + maxSum);
    }
}
