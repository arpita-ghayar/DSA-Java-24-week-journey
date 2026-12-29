/* PROBLEM 1
Integer Overflow Detective
Given an integer array, calculate the sum of all elements.

Constraints:
- Array size up to 100,000.
- Each element may be as large as 2 billion.
- You must return the correct result.
Tasks:
1. Explain why int may fail.
2. Implement the solution using Java.
3. Explain where type casting is needed.
4. Analyze time and space complexity. */

public class IntegerOverflow {
    
    public static void main(String[] args)
    {
        int[] arr ={3,34,67};

        long sum = 0;

        for(int num:arr)
        {
            sum=sum+num;
        }
        System.out.println("Sum="+ sum);

    }
}
