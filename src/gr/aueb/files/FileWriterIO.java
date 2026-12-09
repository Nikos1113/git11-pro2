package gr.aueb.files;
import java.io.IOException;
import java.io.FileWriter;


public class FileWriterIO {
    public static void main(String[] args) {
        try (FileWriter fw = new FileWriter("newFile.txt")){
            String string1 = "Hello World\nAustin Theory is a champion";
            fw.write(string1);
            fw.flush();
        } catch (IOException e){
            System.err.println(e.getMessage());
        }
    }
}
