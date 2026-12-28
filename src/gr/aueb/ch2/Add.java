package gr.aueb.ch2;

public class Add {
    public static void main(String[] args) {
        final int FIRST = 20;
        final int SECOND = 45;
        int sum = 0;

        sum = sum(FIRST,SECOND);

        System.out.println(sum);
    }

    public static int sum(int a, int b){
        return a + b;
    }
}
