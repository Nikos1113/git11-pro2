package gr.aueb.cf;
import java.util.InputMismatchException;
import java.util.Scanner;
public class SelectionSort {

    public static void main(String[] args) {
        try {
            int[] arr1 = new int[5];
            Scanner in = new Scanner(System.in);
            for (int i = 0; i < arr1.length; i++) {
                arr1[i] = in.nextInt();
            }

            selectionSorting(arr1);
        } catch (InputMismatchException e){
            System.err.println("Only numbers accepted." + e.getMessage());
        }
    }

    public static void selectionSorting(int[] arr){
        for (int i = 0; i < arr.length - 1; i++){
            int min_idx = i;
            for (int j = i + 1; j < arr.length; j++){
                if (arr[j] < arr[min_idx]){
                    min_idx = j;
                }
            }

                int temp = arr[i];
                arr[i] = arr[min_idx];
                arr[min_idx] = temp;

        }

        printSortedArray(arr);
    }

    public static void printSortedArray(int[] arr){
        for (int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);
        }
    }
}
