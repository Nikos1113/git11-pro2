package gr.aueb.cf;

public class Main {
    public static void main(String[] args) {
        try {
            int[] array1 = new int[5];
            int sum = 0;

            array1[0] = 43;
            array1[1] = 57;
            array1[2] = 35;
            array1[3] = 47;
            array1[4] = 82;

            for (int i = 0; i < 5; i++){
                sum += array1[i];
            }
            System.out.println("Sum of the array is: " + sum);
        } catch (ArrayIndexOutOfBoundsException e){
            System.err.println(e.getMessage());
        }



    }
}
