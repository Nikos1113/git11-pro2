package gr.aueb.cf;
import java.util.InputMismatchException;
import java.util.Scanner;

public class CheckingTemperature {
    public static void main(String[] args) {
        try {
            int temperature = 0;
            Scanner in = new Scanner(System.in);
            boolean islow = false;
            boolean isCold = false;

            temperature = in.nextInt();

            islow = temperature < 10;

            isCold = (islow) && (temperature < 0);

            System.out.println(islow);
            System.out.println(isCold);
        } catch (InputMismatchException e){
            System.err.println(e.getMessage());
        }
    }
}
