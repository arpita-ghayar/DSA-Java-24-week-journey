/* Build a Fast Integer Parser
Create a custom method:
long nextLong()


It must parse:
- Positive numbers
- Negative numbers
- Zero
- Numbers with many digits
Do not use Scanner, StringTokenizer, or Long.parseLong().

Follow-up: What happens if the number exceeds the long range? Can you detect overflow? */


import java.io.*;

public class Main {

    static class FastScanner {
        private final InputStream in = System.in;

        long nextLong() throws IOException {
            int c;

            // Skip spaces and newlines
            do {
                c = in.read();
            } while (c <= ' ' && c != -1);

            boolean negative = false;

            // Check sign
            if (c == '-') {
                negative = true;
                c = in.read();
            } else if (c == '+') {
                c = in.read();
            }

            long result = 0;

            // Build number digit by digit
            while (c >= '0' && c <= '9') {
                int digit = c - '0';

                // Detect overflow before multiplication
                if (result < (Long.MIN_VALUE + digit) / 10) {
                    throw new ArithmeticException("Long overflow");
                }

                result = result * 10 - digit;

                c = in.read();
            }

            // Negative values already stored as negative
            if (negative) {
                return result;
            }

            // Convert negative result to positive
            if (result == Long.MIN_VALUE) {
                throw new ArithmeticException("Long overflow");
            }

            return -result;
        }
    }

    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner();

        long a = fs.nextLong();
        long b = fs.nextLong();
        long c = fs.nextLong();

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    }
}

