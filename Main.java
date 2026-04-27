import java.util.Scanner; 

public class Main {
  public static void main(String[] args) {
    Scanner Scan = new Scanner(System.in);
        System.out.print("Enter the Code : ");
        int doorCode = Scan.nextInt();
          
    
    if (doorCode == 1337) {
      System.out.println("Correct code.  Door opened.");
    } else {
      System.out.println("Wrong code. Acess Denied.");
      
    }
  }
}
