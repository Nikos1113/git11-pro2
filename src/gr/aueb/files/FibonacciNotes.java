package gr.aueb.files;
import java.io.*;

public class FibonacciNotes {

    public static void main(String[] args) {
        File file = new File("fib.txt");

        try {
            writeFibInFile(file);
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }

        try {
            readFibFile(file);
        } catch (IOException e){
            System.err.println(e.getMessage());
        }
    }

    public static void writeFibInFile(File file) throws IOException{
        try (FileWriter fw = new FileWriter(file); BufferedWriter bw = new BufferedWriter(fw)){

            for (int i = 0; i < 10; i++){
                bw.write(String.valueOf(fibOfANum(i)));
                bw.newLine();
            }

        } catch (IOException e){
            System.err.println(e.getMessage());
            throw e;
        }
    }

    public static void readFibFile(File file) throws IOException{
        try (FileReader fr = new FileReader(file); BufferedReader br = new BufferedReader(fr)){
            String line;

            while ((line = br.readLine()) != null){
                System.out.println(line);
            }
        } catch (IOException e){
            System.err.println(e.getMessage());
            throw e;
        }
    }

    public static int fibOfANum(int number){
        if (number == 0){
            return 0;
        }
        else if (number == 1){
            return 1;
        }
        return fibOfANum(number - 1) + fibOfANum(number - 2);
    }
}
