package gr.aueb.files;
import java.io.*;
import java.nio.*;

public class SortArrayInFile {
    public static void main(String[] args) {
        File file = new File("sorting.txt");

        try {
            writeInFile(file);
        } catch (IOException e){
            System.err.println();
        }
    }

    public static void sortingTheArray(int[] arr){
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
    }

    public static void writeInFile(File file) throws IOException{
        try (FileWriter fw = new FileWriter(file); BufferedWriter bw = new BufferedWriter(fw)){
            int[] arr1 = {65,83,75,89,80};
            String str1;
            sortingTheArray(arr1);

            for (int i = 0; i < arr1.length; i++){
                str1 = convertingNumberToString(arr1[i]);
                bw.write(str1);
                bw.newLine();
            }
        } catch (IOException e){
            System.err.println(e.getMessage());
            throw e;
        }
    }

    public static String convertingNumberToString(int value){
        String str1 = Integer.toString(value) + " : " + (char) value;
        return str1;
    }
}
