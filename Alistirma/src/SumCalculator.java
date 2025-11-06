import java.util.Scanner;

public class SumCalculator {
    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int number = scanner.nextInt();
        int sum = calculateSum(number);
        System.out.println("1 to " + number + " numbers sum is = " + sum);


    }
    public static int calculateSum(int n){
        if (n <= 0) {
            return 0;  // base case to stop recursion
        }
        return n + calculateSum(n-1);
    }
}
