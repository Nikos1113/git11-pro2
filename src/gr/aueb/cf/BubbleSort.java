package gr.aueb.cf;

public class BubbleSort {
    public static void main(String[] args) {
        int[] array = {15, 5, 3, 7, 14};
        int temp;
        boolean isFlagged;
        for (int i = 0; i < array.length; i++){
            isFlagged = false;
            for (int j = 0; j < array.length - i - 1; j++) {
                if (array[j] > array[j + 1]){
                    temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    isFlagged = true;
                }
            }
            if (!isFlagged){
                break;
            }
        }

        printSortedArray(array);
    }


    public static void printSortedArray(int[] arr){
        for (int j : arr) {
            System.out.println(j);
        }
    }
}
