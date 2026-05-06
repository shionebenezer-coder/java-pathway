import java.io.File; 

public class javadeletefolder {
    public static void main(String[] args) { 
    File myObj = new File("javadeletefolderpractical"); 
    if (myObj.delete()) { 
      System.out.println("Deleted the folder: " + myObj.getName());
    } else {
      System.out.println("Failed to delete the folder.");
    } 
  } 
    
}
