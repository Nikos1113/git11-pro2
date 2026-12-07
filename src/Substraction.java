import java.util.Scanner;
public class Substraction {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int number1 = 0;
        int number2 = 0;
        int result = 0;

        number1 = in.nextInt();
        number2 = in.nextInt();

        result = sub(number1,number2);

        System.out.println(result);
    }

    public static int sub(int a, int b){
        return a - b;
    }
}
