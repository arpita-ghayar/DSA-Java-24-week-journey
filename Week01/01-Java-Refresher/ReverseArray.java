/* Array Rotation Engine

Given an integer array 
Example:
Input:  [25 , 56 , 45 , 78]

Output: [78 , 45 , 56 , 25]
 */

public class ReverseArray{

    public static void main(String[] args)
    {
       int[] arr = {25 , 56 , 45 , 78};

       int left = 0;
       int right = arr.length-1;

       System.out.println("The Current array is: ");
          
          for( int i=0;i<(arr.length);i++)
          {
            System.out.println(arr[i]);
          }

       while(left < right)
       {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
       }
       
          System.out.println("The Reverse array is: ");
          
          for( int i=0;i<(arr.length);i++)
          {
            System.out.println(arr[i]);
          }

    }
}