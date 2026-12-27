public class ArraySum {
    public static void main(String[] args) {
        int[] nums = {4, 7, 1, 9};
        int sum = 0;

        for (int n : nums) {
            sum += n;
        }

        System.out.println("Sum = " + sum);
    }
}