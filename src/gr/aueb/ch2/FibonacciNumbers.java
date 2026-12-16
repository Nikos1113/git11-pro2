package gr.aueb.ch2;
import java.util.Scanner;
public class FibonacciNumbers {
    public static void main(String[] args) {
        try{
            Scanner in = new Scanner(System.in);
            int numForFib = 0;

            numForFib = in.nextInt();

            System.out.println(fibOfANumber(numForFib));
        } catch (StackOverflowError e){
            System.err.println(e.getMessage());
        }

    }

    public static int fibOfANumber(int number){
        if (number == 0){
            return 0;
        }
        else if (number == 1){
            return 1;
        }
        return fibOfANumber(number - 1) + fibOfANumber(number - 2);
    }
}
