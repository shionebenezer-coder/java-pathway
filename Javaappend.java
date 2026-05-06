import java.io.FileWriter;
import java.io.IOException;


public class Javaappend {
    public static void main(String[] args) {
    
    try (FileWriter myWriter = new FileWriter("Javawritefile.txt", true)) {
      myWriter.write("\nqwertyuiop!");
    


      System.out.println("Successfully appended to the file.");
    } catch (IOException e) {
      System.out.println("An error occurred.");
      e.printStackTrace();
    }
  }
}
