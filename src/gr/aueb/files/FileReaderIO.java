package gr.aueb.files;
import java.io.FileReader;
import java.io.IOException;

public class FileReaderIO {
    public static void main(String[] args) {

        try (FileReader fr = new FileReader("newFile.txt")){
            int character = 0;

            while ((character = fr.read()) != -1){
                System.out.println((char)character);
            }

        } catch (IOException ex){
            System.err.println(ex.getMessage());
        }
    }
}
