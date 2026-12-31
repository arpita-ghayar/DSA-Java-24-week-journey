/* Fast Input Stress Test
Advanced
Given N integers, calculate:
- Sum
- Minimum
- Maximum
- Number of even integers
- Number of negative integers
Constraints:
- 1 ≤ N ≤ 1,000,000
- Values may be as large as ±10⁹
Requirements:
1. Use BufferedReader + StringTokenizer.
2. Handle negative numbers correctly.
3. Use long for the sum.
4. Do not store the entire array unless needed.
Follow-up: How would you handle input values that exceed the int range? */


import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class FastInputStressTest {

    static BufferedReader br =
            new BufferedReader(new InputStreamReader(System.in));

    static StringTokenizer st;

    // Fast input using BufferedReader + StringTokenizer
    static String next() throws IOException {

        while (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }

        return st.nextToken();
    }

    static long nextLong() throws IOException {
        return Long.parseLong(next());
    }

    public static void main(String[] args) throws IOException {

        int n = (int) nextLong();

        long sum = 0;
        long min = Long.MAX_VALUE;
        long max = Long.MIN_VALUE;

        int evenCount = 0;
        int negativeCount = 0;

        for (int i = 0; i < n; i++) {

            long num = nextLong();

            // Calculate sum
            sum += num;

            // Find minimum
            if (num < min) {
                min = num;
            }

            // Find maximum
            if (num > max) {
                max = num;
            }

            // Count even numbers
            if (num % 2 == 0) {
                evenCount++;
            }

            // Count negative numbers
            if (num < 0) {
                negativeCount++;
            }
        }

        System.out.println("Sum: " + sum);
        System.out.println("Minimum: " + min);
        System.out.println("Maximum: " + max);
        System.out.println("Even Count: " + evenCount);
        System.out.println("Negative Count: " + negativeCount);
    }
}

