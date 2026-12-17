package gr.aueb.cf;

public class InsertionSort {
    public static void main(String[] args) {
        int[] arr1 = {10,5,2,4,6,3,20};

        insertionSorting(arr1);
    }

    public static void insertionSorting(int[] arr){
        if (arr.length == 1){
            return;
        }

        for (int i = 0; i < arr.length; i++){
            for (int j = i; j > 0; j--){
                    if (arr[j - 1] > arr[j]){
                        int temp = arr[j - 1];
                        arr[j - 1] = arr[j];
                        arr[j] = temp;
                }
                    else{
                        break;
                    }
            }
        }
        printSortedArray(arr);
    }

    public static void printSortedArray(int[] arr){

        for (int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);
        }
    }
}
