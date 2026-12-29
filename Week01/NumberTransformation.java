/* PROBLEM 2
Number Transformation Engine
Write a Java method that takes an integer and:
- Reverses its digits.
- Checks whether it is a palindrome.
- Counts the number of digits.
- Returns all results in a structured way.
Constraints:
- Handle zero.
- Handle negative numbers.
- Avoid integer overflow during reversal.
- Don't convert the number to a String. */

public class NumberTransformation {
    
    void NumOperation(int n)
    {
        int temp = n;
        int reverse = 0;
        boolean pal;
        int len = 0;
        int digit=0;

        while(temp > 0)
        {
             digit = temp % 10;
             reverse = reverse * 10 + digit;
             temp = temp / 10;
             len++;
        }

        System.out.println("Reverse of "+ temp +" is " + reverse);

        if(temp == reverse)
        {
            System.out.println(temp + " is palindrome");
        } else{
            System.out.println("Not a palindrome");
        }

        System.out.println("Length is " + len);

    }

    public static void main(String[] args)
    {
        int num=678;

        NumberTransformation n = new NumberTransformation();

        n.NumOperation(num);
    }
}
